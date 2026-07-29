package bi.pds_gl4_g4.gestion_vente.feature.commande.service;

import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteClient;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteCommande;
import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteUtilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.repository.UtilisateurRepository;
import bi.pds_gl4_g4.gestion_vente.feature.client.entity.Client;
import bi.pds_gl4_g4.gestion_vente.feature.client.repository.ClientRepository;
import bi.pds_gl4_g4.gestion_vente.feature.commande.dto.CommandeDTO;
import bi.pds_gl4_g4.gestion_vente.feature.commande.entity.Commande;
import bi.pds_gl4_g4.gestion_vente.feature.commande.repository.CommandeRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;
import bi.pds_gl4_g4.gestion_vente.util.ReferencedException;


@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final ClientRepository clientRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final ApplicationEventPublisher publisher;

    public CommandeService(final CommandeRepository commandeRepository,
            final ClientRepository clientRepository,
            final UtilisateurRepository utilisateurRepository,
            final ApplicationEventPublisher publisher) {
        this.commandeRepository = commandeRepository;
        this.clientRepository = clientRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.publisher = publisher;
    }

    public List<CommandeDTO> findAll() {
        final List<Commande> commandes = commandeRepository.findAll(Sort.by("id"));
        return commandes.stream()
                .map(commande -> mapToDTO(commande, new CommandeDTO()))
                .toList();
    }

    public CommandeDTO get(final Integer id) {
        return commandeRepository.findById(id)
                .map(commande -> mapToDTO(commande, new CommandeDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final CommandeDTO commandeDTO) {
        final Commande commande = new Commande();
        mapToEntity(commandeDTO, commande);
        String username = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        Utilisateur currentUtilisateur = utilisateurRepository.findByUsername(username).orElseThrow(NotFoundException::new);
        commande.setUtilisateur(currentUtilisateur);
        return commandeRepository.save(commande).getId();
    }

    public void update(final Integer id, final CommandeDTO commandeDTO) {
        final Commande commande = commandeRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(commandeDTO, commande);
        commandeRepository.save(commande);
    }

    public void delete(final Integer id) {
        final Commande commande = commandeRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteCommande(id));
        commandeRepository.delete(commande);
    }

    private CommandeDTO mapToDTO(final Commande commande, final CommandeDTO commandeDTO) {
        commandeDTO.setId(commande.getId());
        commandeDTO.setDate(commande.getDate());
        commandeDTO.setTotal(commande.getTotal());
        commandeDTO.setTotalPaye(commande.getTotalPaye());
        commandeDTO.setClient(commande.getClient() == null ? null : commande.getClient().getId());
        commandeDTO.setUtilisateur(commande.getUtilisateur() == null ? null : commande.getUtilisateur().getId());
        return commandeDTO;
    }

    private Commande mapToEntity(final CommandeDTO commandeDTO, final Commande commande) {
        commande.setDate(commandeDTO.getDate());
        commande.setTotal(commandeDTO.getTotal());
        commande.setTotalPaye(commandeDTO.getTotalPaye());
        final Client client = commandeDTO.getClient() == null ? null : clientRepository.findById(commandeDTO.getClient())
                .orElseThrow(() -> new NotFoundException("client not found"));
        commande.setClient(client);
        return commande;
    }

    @EventListener(BeforeDeleteClient.class)
    public void on(final BeforeDeleteClient event) {
        final ReferencedException referencedException = new ReferencedException();
        final Commande clientCommande = commandeRepository.findFirstByClientId(event.getId());
        if (clientCommande != null) {
            referencedException.setKey("client.commande.client.referenced");
            referencedException.addParam(clientCommande.getId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeleteUtilisateur.class)
    public void on(final BeforeDeleteUtilisateur event) {
        final ReferencedException referencedException = new ReferencedException();
        final Commande utilisateurCommande = commandeRepository.findFirstByUtilisateurId(event.getId());
        if (utilisateurCommande != null) {
            referencedException.setKey("utilisateur.commande.utilisateur.referenced");
            referencedException.addParam(utilisateurCommande.getId());
            throw referencedException;
        }
    }

}
