package RestAPI.com.br.TestNvoipJava.demo.controller;

import RestAPI.com.br.TestNvoipJava.demo.domain.dto.MessageResponseDTO;
import RestAPI.com.br.TestNvoipJava.demo.domain.dto.SmsRequestDTO;
import RestAPI.com.br.TestNvoipJava.demo.service.SmsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/clients")
public class SmsController {

    private final SmsService smsService;

    @PostMapping("/{id}/sms")
    public MessageResponseDTO send(@PathVariable Long id, @Valid @RequestBody SmsRequestDTO request) {
        smsService.sendSms(id, request.getMessage());
        return new MessageResponseDTO("SMS solicitado com sucesso.");
    }
}
