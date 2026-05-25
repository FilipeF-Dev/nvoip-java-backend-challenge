package RestAPI.com.br.TestNvoipJava.demo.domain.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequestDTO {
    @NotBlank(message = "Email e obrigatorio.")
    @Email(message = "Email invalido.")
    @Size(max = 150, message = "Email deve ter no maximo 150 caracteres.")
    private String email;

    @NotBlank(message = "Senha e obrigatoria.")
    private String password;
}
