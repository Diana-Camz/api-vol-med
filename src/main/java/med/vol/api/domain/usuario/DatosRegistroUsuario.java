package med.vol.api.domain.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public record DatosRegistroUsuario(
            @NotBlank @Email String email,
            @NotBlank String contrasena

    ) {
    }
