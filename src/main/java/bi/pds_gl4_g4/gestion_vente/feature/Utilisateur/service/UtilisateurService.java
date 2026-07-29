package bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.service;

import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteUtilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.dto.UtilisateurDTO;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;


@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final ApplicationEventPublisher publisher;

    public UtilisateurService(final UtilisateurRepository utilisateurRepository,
            final ApplicationEventPublisher publisher) {
        this.utilisateurRepository = utilisateurRepository;
        this.publisher = publisher;
    }

    public List<UtilisateurDTO> findAll() {
        final List<Utilisateur> utilisateurs = utilisateurRepository.findAll(Sort.by("id"));
        return utilisateurs.stream()
                .map(utilisateur -> mapToDTO(utilisateur, new UtilisateurDTO()))
                .toList();
    }

    public UtilisateurDTO get(final Integer id) {
        return utilisateurRepository.findById(id)
                .map(utilisateur -> mapToDTO(utilisateur, new UtilisateurDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public UtilisateurDTO create(final UtilisateurDTO utilisateurDTO) {
        final Utilisateur utilisateur = new Utilisateur();
        mapToEntity(utilisateurDTO, utilisateur);
        final Utilisateur saved = utilisateurRepository.save(utilisateur);
        return mapToDTO(saved, new UtilisateurDTO());
    }

    public UtilisateurDTO update(final Integer id, final UtilisateurDTO utilisateurDTO) {
        final Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(utilisateurDTO, utilisateur);
        final Utilisateur saved = utilisateurRepository.save(utilisateur);
        return mapToDTO(saved, new UtilisateurDTO());
    }

    public void delete(final Integer id) {
        final Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteUtilisateur(id));
        utilisateurRepository.delete(utilisateur);
    }

    private UtilisateurDTO mapToDTO(final Utilisateur utilisateur,
            final UtilisateurDTO utilisateurDTO) {
        utilisateurDTO.setId(utilisateur.getId());
        utilisateurDTO.setNom(utilisateur.getNom());
        utilisateurDTO.setPrenom(utilisateur.getPrenom());
        utilisateurDTO.setUsername(utilisateur.getUsername());
        utilisateurDTO.setTelephone(utilisateur.getTelephone());
        utilisateurDTO.setMotDePasse(utilisateur.getMotDePasse());
        return utilisateurDTO;
    }

    private Utilisateur mapToEntity(final UtilisateurDTO utilisateurDTO,
            final Utilisateur utilisateur) {
        utilisateur.setNom(utilisateurDTO.getNom());
        utilisateur.setPrenom(utilisateurDTO.getPrenom());
        utilisateur.setUsername(utilisateurDTO.getUsername());
        utilisateur.setTelephone(utilisateurDTO.getTelephone());
        utilisateur.setMotDePasse(utilisateurDTO.getMotDePasse());
        return utilisateur;
    }


    public Utilisateur recupererutilisateur(){
     Authentication authentication =SecurityContextHolder.getContext().getAuthentication();
     String username = authentication.getName();
        Utilisateur utilisateur =utilisateurRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
                 return utilisateur;
    }
   

}
