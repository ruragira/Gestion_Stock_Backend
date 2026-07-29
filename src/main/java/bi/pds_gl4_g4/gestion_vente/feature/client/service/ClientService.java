package bi.pds_gl4_g4.gestion_vente.feature.client.service;

import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import bi.pds_gl4_g4.gestion_vente.events.BeforeDeleteClient;
import bi.pds_gl4_g4.gestion_vente.feature.client.dto.ClientDTO;
import bi.pds_gl4_g4.gestion_vente.feature.client.entity.Client;
import bi.pds_gl4_g4.gestion_vente.feature.client.repository.ClientRepository;
import bi.pds_gl4_g4.gestion_vente.util.NotFoundException;


@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final ApplicationEventPublisher publisher;

    public ClientService(final ClientRepository clientRepository,
            final ApplicationEventPublisher publisher) {
        this.clientRepository = clientRepository;
        this.publisher = publisher;
    }

    public List<ClientDTO> findAll() {
        final List<Client> clients = clientRepository.findAll(Sort.by("id"));
        return clients.stream()
                .map(client -> mapToDTO(client, new ClientDTO()))
                .toList();
    }

    public ClientDTO get(final Integer id) {
        return clientRepository.findById(id)
                .map(client -> mapToDTO(client, new ClientDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public ClientDTO create(final ClientDTO clientDTO) {
        final Client client = new Client();
        mapToEntity(clientDTO, client);
        final Client saved = clientRepository.save(client);
        return mapToDTO(saved, new ClientDTO());
    }

    public ClientDTO update(final Integer id, final ClientDTO clientDTO) {
        final Client client = clientRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(clientDTO, client);
        final Client saved = clientRepository.save(client);
        return mapToDTO(saved, new ClientDTO());
    }

    public void delete(final Integer id) {
        final Client client = clientRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteClient(id));
        clientRepository.delete(client);
    }

    private ClientDTO mapToDTO(final Client client, final ClientDTO clientDTO) {
        clientDTO.setId(client.getId());
        clientDTO.setNom(client.getNom());
        clientDTO.setAdresse(client.getAdresse());
        clientDTO.setTelephone(client.getTelephone());
        clientDTO.setNif(client.getNif());
        clientDTO.setRc(client.getRc());
        return clientDTO;
    }

    private Client mapToEntity(final ClientDTO clientDTO, final Client client) {
        client.setNom(clientDTO.getNom());
        client.setAdresse(clientDTO.getAdresse());
        client.setTelephone(clientDTO.getTelephone());
        client.setNif(clientDTO.getNif());
        client.setRc(clientDTO.getRc());
        return client;
    }

}
