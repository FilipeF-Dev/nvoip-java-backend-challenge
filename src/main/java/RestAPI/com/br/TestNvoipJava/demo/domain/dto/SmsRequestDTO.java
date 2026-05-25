package RestAPI.com.br.TestNvoipJava.demo.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SmsRequestDTO {
    @Pattern(regexp = "\\d{10,13}", message = "Telefone deve conter entre 10 e 13 numeros.")
    private String numberPhone;

    @NotBlank(message = "Mensagem e obrigatoria.")
    @Size(max = 160, message = "Mensagem deve ter no maximo 160 caracteres.")
    private String message;
}
