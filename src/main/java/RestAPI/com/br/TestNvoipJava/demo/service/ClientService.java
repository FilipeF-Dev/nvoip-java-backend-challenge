package RestAPI.com.br.TestNvoipJava.demo.service;

import RestAPI.com.br.TestNvoipJava.demo.database.model.ClientModel;
import RestAPI.com.br.TestNvoipJava.demo.database.repository.ClientRepository;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.ClientDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.ListClientDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.UpdateClientResponseDTO;
import RestAPI.com.br.TestNvoipJava.demo.exception.BadRequestException;
import RestAPI.com.br.TestNvoipJava.demo.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    @Transactional
    public ListClientDTO createClient(ClientDTO clientDTO) {
        if (clientRepository.existsByEmail(clientDTO.getEmail())) {
            throw new BadRequestException("Email ja cadastrado.");
        }

        ClientModel clientModel = new ClientModel();
        clientModel.setName(clientDTO.getName());
        clientModel.setEmail(clientDTO.getEmail());
        clientModel.setPhone(clientDTO.getPhone());

        ClientModel createdClient = clientRepository.save(clientModel);

        return toListClientDTO(createdClient);
    }

    @Transactional(readOnly = true)
    public List<ListClientDTO> findAllClients() {
        return clientRepository.findAll()
                .stream()
                .map(this::toListClientDTO)
                .toList();
    }

    @Transactional
    public void deleteClient(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new ResourceNotFoundException("Cliente nao encontrado.");
        }

        clientRepository.deleteById(id);
    }

    @Transactional
    public UpdateClientResponseDTO editClient(Long id, ClientDTO clientDTO) {
        ClientModel clientModel = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente nao encontrado."));

        if (clientRepository.existsByEmailAndIdNot(clientDTO.getEmail(), id)) {
            throw new BadRequestException("Email ja cadastrado.");
        }

        clientModel.setName(clientDTO.getName());
        clientModel.setEmail(clientDTO.getEmail());
        clientModel.setPhone(clientDTO.getPhone());

        ClientModel updatedClient = clientRepository.save(clientModel);

        return toUpdateClientResponseDTO(updatedClient);
    }

    @Transactional(readOnly = true)
    public ClientModel findClientById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente nao encontrado."));
    }

    private UpdateClientResponseDTO toUpdateClientResponseDTO(ClientModel clientModel) {
        UpdateClientResponseDTO updateClientResponseDTO = new UpdateClientResponseDTO();
        updateClientResponseDTO.setId(clientModel.getId());
        updateClientResponseDTO.setName(clientModel.getName());
        updateClientResponseDTO.setEmail(clientModel.getEmail());
        updateClientResponseDTO.setPhone(clientModel.getPhone());

        return updateClientResponseDTO;
    }

    private ListClientDTO toListClientDTO(ClientModel clientModel) {
        ListClientDTO listClientDTO = new ListClientDTO();
        listClientDTO.setId(clientModel.getId());
        listClientDTO.setName(clientModel.getName());
        listClientDTO.setEmail(clientModel.getEmail());
        listClientDTO.setPhone(clientModel.getPhone());

        return listClientDTO;
    }
}
