package RestAPI.com.br.TestNvoipJava.demo.domain.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDTO {
    @NotBlank(message = "Nome e obrigatorio.")
    @Size(max = 100, message = "Nome deve ter no maximo 100 caracteres.")
    private String name;

    @NotBlank(message = "Email e obrigatorio.")
    @Email(message = "Email invalido.")
    @Size(max = 150, message = "Email deve ter no maximo 150 caracteres.")
    private String email;

    @NotBlank(message = "Senha e obrigatoria.")
    @Size(min = 6, max = 72, message = "Senha deve ter entre 6 e 72 caracteres.")
    private String password;
}
