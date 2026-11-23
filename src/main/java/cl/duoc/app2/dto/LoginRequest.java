package cl.duoc.app2.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class LoginRequest {

    @NotBlank (message = "debe ingresar nombre de usuario")
    String username;

    @NotBlank (message = "debe ingresar contraseña")
    String password;
}
