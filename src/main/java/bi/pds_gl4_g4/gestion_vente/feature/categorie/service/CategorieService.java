package bi.pds_gl4_g4.gestion_vente.feature.categorie.service;

import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteCategorie;
import bi.pds_gl4_g4.gestion_vente.feature.categorie.dto.CategorieDTO;
import bi.pds_gl4_g4.gestion_vente.feature.categorie.entity.Categorie;
import bi.pds_gl4_g4.gestion_vente.feature.categorie.repository.CategorieRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;


@Service
public class CategorieService {

    private final CategorieRepository categorieRepository;
    private final ApplicationEventPublisher publisher;

    public CategorieService(final CategorieRepository categorieRepository,
            final ApplicationEventPublisher publisher) {
        this.categorieRepository = categorieRepository;
        this.publisher = publisher;
    }

    public List<CategorieDTO> findAll() {
        final List<Categorie> categories = categorieRepository.findAll(Sort.by("id"));
        return categories.stream()
                .map(categorie -> mapToDTO(categorie, new CategorieDTO()))
                .toList();
    }

    public CategorieDTO get(final Integer id) {
        return categorieRepository.findById(id)
                .map(categorie -> mapToDTO(categorie, new CategorieDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public CategorieDTO create(final CategorieDTO categorieDTO) {
        final Categorie categorie = new Categorie();
        mapToEntity(categorieDTO, categorie);
        final Categorie saved = categorieRepository.save(categorie);
        return mapToDTO(saved, new CategorieDTO());
    }

    public CategorieDTO update(final Integer id, final CategorieDTO categorieDTO) {
        final Categorie categorie = categorieRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(categorieDTO, categorie);
        final Categorie saved = categorieRepository.save(categorie);
        return mapToDTO(saved, new CategorieDTO());
    }

    public void delete(final Integer id) {
        final Categorie categorie = categorieRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteCategorie(id));
        categorieRepository.delete(categorie);
    }

    private CategorieDTO mapToDTO(final Categorie categorie, final CategorieDTO categorieDTO) {
        categorieDTO.setId(categorie.getId());
        categorieDTO.setNom(categorie.getNom());
        categorieDTO.setDescription(categorie.getDescription());
        return categorieDTO;
    }

    private Categorie mapToEntity(final CategorieDTO categorieDTO, final Categorie categorie) {
        categorie.setNom(categorieDTO.getNom());
        categorie.setDescription(categorieDTO.getDescription());
        return categorie;
    }

}
