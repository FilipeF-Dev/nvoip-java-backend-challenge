package RestAPI.com.br.TestNvoipJava.demo.controller;

import RestAPI.com.br.TestNvoipJava.demo.domain.dto.MessageResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck {

    @GetMapping("/healthcheck")
    public ResponseEntity<MessageResponseDTO> health() {
        return ResponseEntity.ok(new MessageResponseDTO("API online."));
    }
}
