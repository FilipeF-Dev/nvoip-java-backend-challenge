package RestAPI.com.br.TestNvoipJava.demo.domain.dto;

import lombok.Data;

@Data
public class LoginResponseDTO {
    private String token;
    private LoginUserDataDTO user;
}
