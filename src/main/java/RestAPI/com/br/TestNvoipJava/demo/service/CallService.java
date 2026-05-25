package RestAPI.com.br.TestNvoipJava.demo.service;

import RestAPI.com.br.TestNvoipJava.demo.config.ClientCall;
import RestAPI.com.br.TestNvoipJava.demo.database.model.ClientModel;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.CallRequestDTO;
import RestAPI.com.br.TestNvoipJava.demo.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CallService {

    private final ClientService clientService;
    private final ClientCall client;

    public void triggerCall(Long id) {
        ClientModel clientModel = clientService.findClientById(id);

        if (clientModel.getPhone() == null || clientModel.getPhone().isBlank()) {
            throw new BadRequestException("Cliente nao possui telefone cadastrado.");
        }

        CallRequestDTO callRequest = new CallRequestDTO();
        callRequest.setCaller("USUÁRIO SIP");
        callRequest.setCalled(clientModel.getPhone());

        client.triggerCall(callRequest);
    }
}
