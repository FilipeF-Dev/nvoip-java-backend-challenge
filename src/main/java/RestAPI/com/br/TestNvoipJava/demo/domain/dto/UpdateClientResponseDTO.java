package RestAPI.com.br.TestNvoipJava.demo.domain.dto;

import lombok.Data;

@Data
public class UpdateClientResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
}
