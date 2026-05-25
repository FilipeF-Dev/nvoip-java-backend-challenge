package RestAPI.com.br.TestNvoipJava.demo.service;

import RestAPI.com.br.TestNvoipJava.demo.config.ClientSms;
import RestAPI.com.br.TestNvoipJava.demo.database.model.ClientModel;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.SmsRequestDTO;
import RestAPI.com.br.TestNvoipJava.demo.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SmsService {

    private final ClientService clientService;
    private final ClientSms client;

    public void sendSms(Long id, String message) {
        ClientModel clientModel = clientService.findClientById(id);

        if (clientModel.getPhone() == null || clientModel.getPhone().isBlank()) {
            throw new BadRequestException("Cliente nao possui telefone cadastrado.");
        }

        SmsRequestDTO smsRequest = new SmsRequestDTO();
        smsRequest.setMessage(message);
        smsRequest.setNumberPhone(clientModel.getPhone());

        client.triggerSms(smsRequest);
    }
}
