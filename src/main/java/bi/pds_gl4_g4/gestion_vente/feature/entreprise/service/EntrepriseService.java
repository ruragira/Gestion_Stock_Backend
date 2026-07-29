package bi.pds_gl4_g4.gestion_vente.feature.entreprise.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.feature.entreprise.dto.EntrepriseDTO;
import bi.pds_gl4_g4.gestion_vente.feature.entreprise.entity.Entreprise;
import bi.pds_gl4_g4.gestion_vente.feature.entreprise.repository.EntrepriseRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;


@Service
public class EntrepriseService {

    private final EntrepriseRepository entrepriseRepository;

    public EntrepriseService(final EntrepriseRepository entrepriseRepository) {
        this.entrepriseRepository = entrepriseRepository;
    }

    public List<EntrepriseDTO> findAll() {
        final List<Entreprise> entreprises = entrepriseRepository.findAll(Sort.by("id"));
        return entreprises.stream()
                .map(entreprise -> mapToDTO(entreprise, new EntrepriseDTO()))
                .toList();
    }

    public EntrepriseDTO get(final Integer id) {
        return entrepriseRepository.findById(id)
                .map(entreprise -> mapToDTO(entreprise, new EntrepriseDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public EntrepriseDTO create(final EntrepriseDTO entrepriseDTO) {
        final Entreprise entreprise = new Entreprise();
        mapToEntity(entrepriseDTO, entreprise);
        final Entreprise saved = entrepriseRepository.save(entreprise);
        return mapToDTO(saved, new EntrepriseDTO());
    }

    public EntrepriseDTO update(final Integer id, final EntrepriseDTO entrepriseDTO) {
        final Entreprise entreprise = entrepriseRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(entrepriseDTO, entreprise);
        final Entreprise saved = entrepriseRepository.save(entreprise);
        return mapToDTO(saved, new EntrepriseDTO());
    }

    public void delete(final Integer id) {
        final Entreprise entreprise = entrepriseRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        entrepriseRepository.delete(entreprise);
    }

    private EntrepriseDTO mapToDTO(final Entreprise entreprise, final EntrepriseDTO entrepriseDTO) {
        entrepriseDTO.setId(entreprise.getId());
        entrepriseDTO.setNom(entreprise.getNom());
        entrepriseDTO.setAdresse(entreprise.getAdresse());
        entrepriseDTO.setTelephone(entreprise.getTelephone());
        entrepriseDTO.setNif(entreprise.getNif());
        entrepriseDTO.setRc(entreprise.getRc());
        entrepriseDTO.setAssujettieTva(entreprise.getAssujettieTva());
        entrepriseDTO.setLogo(entreprise.getLogo());
        return entrepriseDTO;
    }

    private Entreprise mapToEntity(final EntrepriseDTO entrepriseDTO, final Entreprise entreprise) {
        entreprise.setNom(entrepriseDTO.getNom());
        entreprise.setAdresse(entrepriseDTO.getAdresse());
        entreprise.setTelephone(entrepriseDTO.getTelephone());
        entreprise.setNif(entrepriseDTO.getNif());
        entreprise.setRc(entrepriseDTO.getRc());
        entreprise.setAssujettieTva(entrepriseDTO.getAssujettieTva());
        entreprise.setLogo(entrepriseDTO.getLogo());
        return entreprise;
    }

}
