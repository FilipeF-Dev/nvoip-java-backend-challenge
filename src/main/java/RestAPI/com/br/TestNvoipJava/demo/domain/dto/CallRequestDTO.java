package RestAPI.com.br.TestNvoipJava.demo.domain.dto;

import lombok.Data;

@Data
public class CallRequestDTO {

    private String caller;
    private String called;
}
