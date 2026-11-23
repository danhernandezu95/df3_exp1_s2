
package cl.duoc.app2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioRequest {

    @JsonProperty("idUsuario")
    @PositiveOrZero(message = "El ID debe ser mayor o igual a cero")
    Long id;

    @NotBlank(message = "Debe ingresar nombre de usuario")
    @Size(min = 4, message = "El usuario debe tener al menos 4 caracteres")
    String username;

    @NotBlank(message = "Debe ingresar contraseña")
    @Size(min = 6, max = 12,
          message = "La contraseña debe tener entre 6 y 12 caracteres")
    @Pattern(
        regexp = "^(?=.*[A-Za-z])(?=.*[0-9])(?=.*[^A-Za-z0-9\\s]).{6,12}$",
        message = "La contraseña debe contener letras, números y caracteres especiales"
    )
    String password;

    @NotBlank(message = "Debe ingresar rol de usuario")
    String role;

}
