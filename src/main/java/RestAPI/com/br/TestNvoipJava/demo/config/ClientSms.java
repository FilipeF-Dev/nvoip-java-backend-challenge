package RestAPI.com.br.TestNvoipJava.demo.config;

import RestAPI.com.br.TestNvoipJava.demo.domain.dto.SmsRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "clientSms",url = "https://api.nvoip.com.br")
public interface ClientSms {

    @PostMapping("/v2/sms")
    void triggerSms(@RequestBody SmsRequestDTO request);
}
