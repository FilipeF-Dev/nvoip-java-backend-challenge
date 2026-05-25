package RestAPI.com.br.TestNvoipJava.demo.controller;

import RestAPI.com.br.TestNvoipJava.demo.domain.dto.ClientDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.ListClientDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.MessageResponseDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.UpdateClientResponseDTO;
import RestAPI.com.br.TestNvoipJava.demo.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ListClientDTO createClient(@Valid @RequestBody ClientDTO clientDto) {
        return clientService.createClient(clientDto);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ListClientDTO> findAll() {
        return clientService.findAllClients();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public MessageResponseDTO deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
        return new MessageResponseDTO("Cliente deletado com sucesso.");
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UpdateClientResponseDTO updateClient(@PathVariable Long id, @Valid @RequestBody ClientDTO clientDto) {
        return clientService.editClient(id, clientDto);
    }
}
