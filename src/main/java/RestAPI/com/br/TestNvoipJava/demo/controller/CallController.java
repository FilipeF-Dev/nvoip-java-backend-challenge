package RestAPI.com.br.TestNvoipJava.demo.controller;

import RestAPI.com.br.TestNvoipJava.demo.domain.dto.MessageResponseDTO;
import RestAPI.com.br.TestNvoipJava.demo.service.CallService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/clients")
public class CallController {

    private final CallService callService;

    @PostMapping("/{id}/call")
    public MessageResponseDTO send(@PathVariable Long id) {
        callService.triggerCall(id);
        return new MessageResponseDTO("Ligacao solicitada com sucesso.");
    }
}
