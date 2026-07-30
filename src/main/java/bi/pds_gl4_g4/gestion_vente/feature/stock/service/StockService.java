package bi.pds_gl4_g4.gestion_vente.feature.stock.service;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;
import bi.pds_gl4_g4.gestion_vente.feature.produits.dto.ProduitDTO;

import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteProduit;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteStock;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteUtilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.feature.produits.entity.Produit;
import bi.pds_gl4_g4.gestion_vente.feature.produits.repository.ProduitRepository;
import bi.pds_gl4_g4.gestion_vente.feature.stock.dto.StockDTO;
import bi.pds_gl4_g4.gestion_vente.feature.stock.dto.InStockDTO;
import bi.pds_gl4_g4.gestion_vente.feature.stock.entity.Stock;
import bi.pds_gl4_g4.gestion_vente.feature.stock.repository.StockRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;


@Service
public class StockService {

    private final StockRepository stockRepository;
    private final ProduitRepository produitRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final ApplicationEventPublisher publisher;

    public StockService(final StockRepository stockRepository,
            final ProduitRepository produitRepository,
            final UtilisateurRepository utilisateurRepository,
            final ApplicationEventPublisher publisher) {
        this.stockRepository = stockRepository;
        this.produitRepository = produitRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.publisher = publisher;
    }

    public List<StockDTO> findAll() {
        final List<Stock> stocks = stockRepository.findAll(Sort.by("id"));
        return stocks.stream()
                .map(stock -> mapToDTO(stock, new StockDTO()))
                .toList();
    }

    public StockDTO get(final Integer id) {
        return stockRepository.findById(id)
                .map(stock -> mapToDTO(stock, new StockDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public StockDTO create(final InStockDTO stockDTO) {
        final Stock stock = new Stock();
        mapToEntity(stockDTO, stock);
        String username = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        Utilisateur currentUtilisateur = utilisateurRepository.findByUsername(username).orElseThrow(NotFoundException::new);
        stock.setUtilisateur(currentUtilisateur);
        final Produit produit = (stockDTO.getProduit() == null) ? null : produitRepository.findById(stockDTO.getProduit())
                .orElseThrow(() -> new NotFoundException("produit not found"));
        stock.setQuantiteInitiale(stockDTO.getQuantiteInitiale());
        produit.setQuantite(produit.getQuantite() + stockDTO.getQuantite());
        produitRepository.save(produit);
        final Stock saved = stockRepository.save(stock);
        return mapToDTO(saved, new StockDTO());
    }

    public StockDTO update(final Integer id, final StockDTO stockDTO) {
        final Stock stock = stockRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(stockDTO, stock);
        final Stock saved = stockRepository.save(stock);
        return mapToDTO(saved, new StockDTO());
    }

    public void delete(final Integer id) {
        final Stock stock = stockRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteStock(id));
        stockRepository.delete(stock);
    }

    private StockDTO mapToDTO(final Stock stock, final StockDTO stockDTO) {
        stockDTO.setId(stock.getId());
        stockDTO.setDateEntree(stock.getDateEntree());
        stockDTO.setQuantiteInitiale(stock.getQuantiteInitiale());
        stockDTO.setQuantite(stock.getQuantite());
        stockDTO.setDateExpiration(stock.getDateExpiration());
        if (stock.getProduit() != null) {
            ProduitDTO nestedDTO = new ProduitDTO();
            nestedDTO.setId(stock.getProduit().getId());
            stockDTO.setProduit(nestedDTO);
        } else {
            stockDTO.setProduit(null);
        }
        if (stock.getUtilisateur() != null) {
            UtilisateurDTO nestedDTO = new UtilisateurDTO();
            nestedDTO.setId(stock.getUtilisateur().getId());
            stockDTO.setUtilisateur(nestedDTO);
        } else {
            stockDTO.setUtilisateur(null);
        }
        return stockDTO;
    }

    private Stock mapToEntity(final StockDTO stockDTO, final Stock stock) {
        stock.setDateEntree(stockDTO.getDateEntree());
        stock.setQuantiteInitiale(stockDTO.getQuantiteInitiale());
        stock.setQuantite(stockDTO.getQuantite());
        stock.setDateExpiration(stockDTO.getDateExpiration());
        final Produit produit = (stockDTO.getProduit() == null || stockDTO.getProduit().getId() == null) ? null : produitRepository.findById(stockDTO.getProduit().getId())
                .orElseThrow(() -> new NotFoundException("produit not found"));
        stock.setProduit(produit);
        return stock;
    }

    private Stock mapToEntity(final InStockDTO stockDTO, final Stock stock) {
        stock.setDateEntree(stockDTO.getDateEntree());
        stock.setQuantiteInitiale(stockDTO.getQuantiteInitiale());
        stock.setQuantite(stockDTO.getQuantite());
        stock.setDateExpiration(stockDTO.getDateExpiration());
        final Produit produit = (stockDTO.getProduit() == null) ? null : produitRepository.findById(stockDTO.getProduit())
                .orElseThrow(() -> new NotFoundException("produit not found"));
        stock.setProduit(produit);
        return stock;
    }

    @EventListener(BeforeDeleteProduit.class)
    public void on(final BeforeDeleteProduit event) {
        final ReferencedException referencedException = new ReferencedException();
        final Stock produitStock = stockRepository.findFirstByProduitId(event.getId());
        if (produitStock != null) {
            referencedException.setKey("produit.stock.produit.referenced");
            referencedException.addParam(produitStock.getId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeleteUtilisateur.class)
    public void on(final BeforeDeleteUtilisateur event) {
        final ReferencedException referencedException = new ReferencedException();
        final Stock utilisateurStock = stockRepository.findFirstByUtilisateurId(event.getId());
        if (utilisateurStock != null) {
            referencedException.setKey("utilisateur.stock.utilisateur.referenced");
            referencedException.addParam(utilisateurStock.getId());
            throw referencedException;
        }
    }

}
