package bi.pds_gl4_g4.gestion_vente.service;

import bi.pds_gl4_g4.gestion_vente.feature.stock.dto.StockDTO;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;

import java.util.List;

import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.domain.Requisition;
import bi.pds_gl4_g4.gestion_vente.feature.produits.entity.Produit;
import bi.pds_gl4_g4.gestion_vente.feature.produits.repository.ProduitRepository;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteStock;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteUtilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.feature.stock.entity.Stock;
import bi.pds_gl4_g4.gestion_vente.feature.stock.repository.StockRepository;
import bi.pds_gl4_g4.gestion_vente.model.RequisitionDTO;
import bi.pds_gl4_g4.gestion_vente.model.InRequisitionDTO;
import bi.pds_gl4_g4.gestion_vente.repos.RequisitionRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;


@Service
public class RequisitionService {

    private final RequisitionRepository requisitionRepository;
    private final StockRepository stockRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final ProduitRepository produitRepository;

    public RequisitionService(
        final RequisitionRepository requisitionRepository,
        final StockRepository stockRepository,
        final UtilisateurRepository utilisateurRepository,
        final ProduitRepository produitRepository
    ) {
        this.requisitionRepository = requisitionRepository;
        this.stockRepository = stockRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.produitRepository = produitRepository;
    }

    public List<RequisitionDTO> findAll() {
        final List<Requisition> requisitions = requisitionRepository.findAll(Sort.by("id"));
        return requisitions.stream()
                .map(requisition -> mapToDTO(requisition, new RequisitionDTO()))
                .toList();
    }

    public RequisitionDTO get(final Integer id) {
        return requisitionRepository.findById(id)
                .map(requisition -> mapToDTO(requisition, new RequisitionDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public RequisitionDTO create(final InRequisitionDTO requisitionDTO) {
        final Requisition requisition = new Requisition();
        mapToEntity(requisitionDTO, requisition);
        String username = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        Utilisateur currentUtilisateur = utilisateurRepository.findByUsername(username).orElseThrow(NotFoundException::new);
        requisition.setUtilisateur(currentUtilisateur);
        final Requisition saved = requisitionRepository.save(requisition);

        final Stock stock = (requisitionDTO.getStock() == null) ? null : stockRepository.findById(requisitionDTO.getStock())
                .orElseThrow(() -> new NotFoundException("stock not found"));
        final Produit produit = (stock.getProduit() == null) ? null : produitRepository.findById(stock.getProduit().getId())
                .orElseThrow(() -> new NotFoundException("produit not found"));
        produit.setQuantite(produit.getQuantite() + requisitionDTO.getQuantite());
        stock.setQuantite(stock.getQuantite() - requisitionDTO.getQuantite());
        if(stock.getQuantite() < 0) {
            throw new NotFoundException("Stock insufisant, il n'en reste que " + stock.getQuantite() + " en stock");
        }
        produitRepository.save(produit);
        stockRepository.save(stock);
        return mapToDTO(saved, new RequisitionDTO());
    }

    public RequisitionDTO update(final Integer id, final RequisitionDTO requisitionDTO) {
        final Requisition requisition = requisitionRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(requisitionDTO, requisition);
        final Requisition saved = requisitionRepository.save(requisition);
        return mapToDTO(saved, new RequisitionDTO());
    }

    public void delete(final Integer id) {
        final Requisition requisition = requisitionRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        final Stock stock = requisition.getStock();
        stock.setQuantite(stock.getQuantite() + requisition.getQuantite());
        final Produit produit = stock.getProduit();
        produit.setQuantite(produit.getQuantite() - requisition.getQuantite());
        stockRepository.save(stock);
        produitRepository.save(produit);
        requisitionRepository.delete(requisition);
    }

    private RequisitionDTO mapToDTO(final Requisition requisition, final RequisitionDTO requisitionDTO) {
        requisitionDTO.setId(requisition.getId());
        requisitionDTO.setQuantite(requisition.getQuantite());
        requisitionDTO.setDate(requisition.getDate());
        if (requisition.getStock() != null) {
            StockDTO nestedDTO = new StockDTO();
            nestedDTO.setId(requisition.getStock().getId());
            requisitionDTO.setStock(nestedDTO);
        } else {
            requisitionDTO.setStock(null);
        }
        if (requisition.getUtilisateur() != null) {
            UtilisateurDTO nestedDTO = new UtilisateurDTO();
            nestedDTO.setId(requisition.getUtilisateur().getId());
            requisitionDTO.setUtilisateur(nestedDTO);
        } else {
            requisitionDTO.setUtilisateur(null);
        }
        return requisitionDTO;
    }

    private Requisition mapToEntity(final RequisitionDTO requisitionDTO, final Requisition requisition) {
        requisition.setQuantite(requisitionDTO.getQuantite());
        requisition.setDate(requisitionDTO.getDate());
        final Stock stock = (requisitionDTO.getStock() == null || requisitionDTO.getStock().getId() == null) ? null : stockRepository.findById(requisitionDTO.getStock().getId())
                .orElseThrow(() -> new NotFoundException("stock not found"));
        requisition.setStock(stock);
        return requisition;
    }

    private Requisition mapToEntity(final InRequisitionDTO requisitionDTO, final Requisition requisition) {
        requisition.setQuantite(requisitionDTO.getQuantite());
        requisition.setDate(requisitionDTO.getDate());
        final Stock stock = (requisitionDTO.getStock() == null) ? null : stockRepository.findById(requisitionDTO.getStock())
                .orElseThrow(() -> new NotFoundException("stock not found"));
        requisition.setStock(stock);
        return requisition;
    }

    @EventListener(BeforeDeleteStock.class)
    public void on(final BeforeDeleteStock event) {
        final ReferencedException referencedException = new ReferencedException();
        final Requisition stockRequisition = requisitionRepository.findFirstByStockId(event.getId());
        if (stockRequisition != null) {
            referencedException.setKey("stock.requisition.stock.referenced");
            referencedException.addParam(stockRequisition.getId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeleteUtilisateur.class)
    public void on(final BeforeDeleteUtilisateur event) {
        final ReferencedException referencedException = new ReferencedException();
        final Requisition utilisateurRequisition = requisitionRepository.findFirstByUtilisateurId(event.getId());
        if (utilisateurRequisition != null) {
            referencedException.setKey("utilisateur.requisition.utilisateur.referenced");
            referencedException.addParam(utilisateurRequisition.getId());
            throw referencedException;
        }
    }

}
