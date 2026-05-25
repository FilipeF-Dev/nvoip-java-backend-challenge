package RestAPI.com.br.TestNvoipJava.demo.domain.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ClientDTO {
    @NotBlank(message = "Nome e obrigatorio.")
    @Size(max = 100, message = "Nome deve ter no maximo 100 caracteres.")
    private String name;

    @NotBlank(message = "Email e obrigatorio.")
    @Email(message = "Email invalido.")
    @Size(max = 150, message = "Email deve ter no maximo 150 caracteres.")
    private String email;

    @NotBlank(message = "Telefone e obrigatorio.")
    @Pattern(regexp = "\\d{10,13}", message = "Telefone deve conter entre 10 e 13 numeros.")
    private String phone;
}
