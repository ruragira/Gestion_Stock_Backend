package bi.pds_gl4_g4.gestion_vente.service;

import java.util.List;

import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.domain.Requisition;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteStock;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteUtilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.feature.stock.entity.Stock;
import bi.pds_gl4_g4.gestion_vente.feature.stock.repository.StockRepository;
import bi.pds_gl4_g4.gestion_vente.model.RequisitionDTO;
import bi.pds_gl4_g4.gestion_vente.repos.RequisitionRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;


@Service
public class RequisitionService {

    private final RequisitionRepository requisitionRepository;
    private final StockRepository stockRepository;
    private final UtilisateurRepository utilisateurRepository;

    public RequisitionService(final RequisitionRepository requisitionRepository,
            final StockRepository stockRepository,
            final UtilisateurRepository utilisateurRepository) {
        this.requisitionRepository = requisitionRepository;
        this.stockRepository = stockRepository;
        this.utilisateurRepository = utilisateurRepository;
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

    public Integer create(final RequisitionDTO requisitionDTO) {
        final Requisition requisition = new Requisition();
        mapToEntity(requisitionDTO, requisition);
        String username = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        Utilisateur currentUtilisateur = utilisateurRepository.findByUsername(username).orElseThrow(NotFoundException::new);
        requisition.setUtilisateur(currentUtilisateur);
        return requisitionRepository.save(requisition).getId();
    }

    public void update(final Integer id, final RequisitionDTO requisitionDTO) {
        final Requisition requisition = requisitionRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(requisitionDTO, requisition);
        requisitionRepository.save(requisition);
    }

    public void delete(final Integer id) {
        final Requisition requisition = requisitionRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        requisitionRepository.delete(requisition);
    }

    private RequisitionDTO mapToDTO(final Requisition requisition,
            final RequisitionDTO requisitionDTO) {
        requisitionDTO.setId(requisition.getId());
        requisitionDTO.setQuantite(requisition.getQuantite());
        requisitionDTO.setDate(requisition.getDate());
        requisitionDTO.setStock(requisition.getStock() == null ? null : requisition.getStock().getId());
        requisitionDTO.setUtilisateur(requisition.getUtilisateur() == null ? null : requisition.getUtilisateur().getId());
        return requisitionDTO;
    }

    private Requisition mapToEntity(final RequisitionDTO requisitionDTO,
            final Requisition requisition) {
        requisition.setQuantite(requisitionDTO.getQuantite());
        requisition.setDate(requisitionDTO.getDate());
        final Stock stock = requisitionDTO.getStock() == null ? null : stockRepository.findById(requisitionDTO.getStock())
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
