package bi.pds_gl4_g4.gestion_vente.feature.groupe.service;

import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteGroupe;
import bi.pds_gl4_g4.gestion_vente.feature.groupe.dto.GroupeDTO;
import bi.pds_gl4_g4.gestion_vente.feature.groupe.entity.Groupe;
import bi.pds_gl4_g4.gestion_vente.feature.groupe.repository.GroupeRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;


@Service
public class GroupeService {

    private final GroupeRepository groupeRepository;
    private final ApplicationEventPublisher publisher;

    public GroupeService(final GroupeRepository groupeRepository,
            final ApplicationEventPublisher publisher) {
        this.groupeRepository = groupeRepository;
        this.publisher = publisher;
    }

    public List<GroupeDTO> findAll() {
        final List<Groupe> groupes = groupeRepository.findAll(Sort.by("id"));
        return groupes.stream()
                .map(groupe -> mapToDTO(groupe, new GroupeDTO()))
                .toList();
    }

    public GroupeDTO get(final Integer id) {
        return groupeRepository.findById(id)
                .map(groupe -> mapToDTO(groupe, new GroupeDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public GroupeDTO create(final GroupeDTO groupeDTO) {
        final Groupe groupe = new Groupe();
        mapToEntity(groupeDTO, groupe);
        final Groupe saved = groupeRepository.save(groupe);
        return mapToDTO(saved, new GroupeDTO());
    }

    public GroupeDTO update(final Integer id, final GroupeDTO groupeDTO) {
        final Groupe groupe = groupeRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(groupeDTO, groupe);
        final Groupe saved = groupeRepository.save(groupe);
        return mapToDTO(saved, new GroupeDTO());
    }

    public void delete(final Integer id) {
        final Groupe groupe = groupeRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteGroupe(id));
        groupeRepository.delete(groupe);
    }

    private GroupeDTO mapToDTO(final Groupe groupe, final GroupeDTO groupeDTO) {
        groupeDTO.setId(groupe.getId());
        groupeDTO.setNom(groupe.getNom());
        return groupeDTO;
    }

    private Groupe mapToEntity(final GroupeDTO groupeDTO, final Groupe groupe) {
        groupe.setNom(groupeDTO.getNom());
        return groupe;
    }

}
