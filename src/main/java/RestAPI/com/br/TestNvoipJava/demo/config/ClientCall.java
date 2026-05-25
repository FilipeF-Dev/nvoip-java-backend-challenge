package RestAPI.com.br.TestNvoipJava.demo.config;

import RestAPI.com.br.TestNvoipJava.demo.domain.dto.CallRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "clientCall",
        url = "https://api.nvoip.com.br/v2"
)
public interface ClientCall {

    @PostMapping("/calls/")
    void triggerCall(@RequestBody CallRequestDTO request);
}
