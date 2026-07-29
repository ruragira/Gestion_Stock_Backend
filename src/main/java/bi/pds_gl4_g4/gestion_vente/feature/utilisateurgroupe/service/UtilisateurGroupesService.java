package bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.service;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;
import bi.pds_gl4_g4.gestion_vente.feature.groupe.dto.GroupeDTO;

import java.util.List;

import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteGroupe;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteUtilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.feature.groupe.entity.Groupe;
import bi.pds_gl4_g4.gestion_vente.feature.groupe.repository.GroupeRepository;
import bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.dto.UtilisateurGroupesDTO;
import bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.entity.UtilisateurGroupes;
import bi.pds_gl4_g4.gestion_vente.feature.utilisateurgroupe.repository.UtilisateurGroupesRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;


@Service
public class UtilisateurGroupesService {

    private final UtilisateurGroupesRepository utilisateurGroupesRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final GroupeRepository groupeRepository;

    public UtilisateurGroupesService(
            final UtilisateurGroupesRepository utilisateurGroupesRepository,
            final UtilisateurRepository utilisateurRepository,
            final GroupeRepository groupeRepository) {
        this.utilisateurGroupesRepository = utilisateurGroupesRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.groupeRepository = groupeRepository;
    }

    public List<UtilisateurGroupesDTO> findAll() {
        final List<UtilisateurGroupes> utilisateurGroupeses = utilisateurGroupesRepository.findAll(Sort.by("id"));
        return utilisateurGroupeses.stream()
                .map(utilisateurGroupes -> mapToDTO(utilisateurGroupes, new UtilisateurGroupesDTO()))
                .toList();
    }

    public UtilisateurGroupesDTO get(final Integer id) {
        return utilisateurGroupesRepository.findById(id)
                .map(utilisateurGroupes -> mapToDTO(utilisateurGroupes, new UtilisateurGroupesDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public UtilisateurGroupesDTO create(final UtilisateurGroupesDTO utilisateurGroupesDTO) {
        final UtilisateurGroupes utilisateurGroupes = new UtilisateurGroupes();
        mapToEntity(utilisateurGroupesDTO, utilisateurGroupes);
        String username = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        Utilisateur currentUtilisateur = utilisateurRepository.findByUsername(username).orElseThrow(NotFoundException::new);
        utilisateurGroupes.setUtilisateur(currentUtilisateur);
        final UtilisateurGroupes saved = utilisateurGroupesRepository.save(utilisateurGroupes);
        return mapToDTO(saved, new UtilisateurGroupesDTO());
    }

    public UtilisateurGroupesDTO update(final Integer id, final UtilisateurGroupesDTO utilisateurGroupesDTO) {
        final UtilisateurGroupes utilisateurGroupes = utilisateurGroupesRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(utilisateurGroupesDTO, utilisateurGroupes);
        final UtilisateurGroupes saved = utilisateurGroupesRepository.save(utilisateurGroupes);
        return mapToDTO(saved, new UtilisateurGroupesDTO());
    }

    public void delete(final Integer id) {
        final UtilisateurGroupes utilisateurGroupes = utilisateurGroupesRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        utilisateurGroupesRepository.delete(utilisateurGroupes);
    }

    private UtilisateurGroupesDTO mapToDTO(final UtilisateurGroupes utilisateurGroupes,
            final UtilisateurGroupesDTO utilisateurGroupesDTO) {
        utilisateurGroupesDTO.setId(utilisateurGroupes.getId());
        if (utilisateurGroupes.getUtilisateur() != null) {
            UtilisateurDTO nestedDTO = new UtilisateurDTO();
            nestedDTO.setId(utilisateurGroupes.getUtilisateur().getId());
            utilisateurGroupesDTO.setUtilisateur(nestedDTO);
        } else {
            utilisateurGroupesDTO.setUtilisateur(null);
        }
        if (utilisateurGroupes.getGroupe() != null) {
            GroupeDTO nestedDTO = new GroupeDTO();
            nestedDTO.setId(utilisateurGroupes.getGroupe().getId());
            utilisateurGroupesDTO.setGroupe(nestedDTO);
        } else {
            utilisateurGroupesDTO.setGroupe(null);
        }
        return utilisateurGroupesDTO;
    }

    private UtilisateurGroupes mapToEntity(final UtilisateurGroupesDTO utilisateurGroupesDTO,
            final UtilisateurGroupes utilisateurGroupes) {

        final Groupe groupe = (utilisateurGroupesDTO.getGroupe() == null || utilisateurGroupesDTO.getGroupe().getId() == null) ? null : groupeRepository.findById(utilisateurGroupesDTO.getGroupe().getId())
                .orElseThrow(() -> new NotFoundException("groupe not found"));
        utilisateurGroupes.setGroupe(groupe);
        return utilisateurGroupes;
    }

    @EventListener(BeforeDeleteUtilisateur.class)
    public void on(final BeforeDeleteUtilisateur event) {
        final ReferencedException referencedException = new ReferencedException();
        final UtilisateurGroupes utilisateurUtilisateurGroupes = utilisateurGroupesRepository.findFirstByUtilisateurId(event.getId());
        if (utilisateurUtilisateurGroupes != null) {
            referencedException.setKey("utilisateur.utilisateurGroupes.utilisateur.referenced");
            referencedException.addParam(utilisateurUtilisateurGroupes.getId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeleteGroupe.class)
    public void on(final BeforeDeleteGroupe event) {
        final ReferencedException referencedException = new ReferencedException();
        final UtilisateurGroupes groupeUtilisateurGroupes = utilisateurGroupesRepository.findFirstByGroupeId(event.getId());
        if (groupeUtilisateurGroupes != null) {
            referencedException.setKey("groupe.utilisateurGroupes.groupe.referenced");
            referencedException.addParam(groupeUtilisateurGroupes.getId());
            throw referencedException;
        }
    }

}
