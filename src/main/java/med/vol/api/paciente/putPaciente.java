package med.vol.api.paciente;

import jakarta.validation.constraints.NotNull;
import med.vol.api.direccion.DatosDireccion;

public record putPaciente(
        @NotNull Long id,
        String nombre,
        String telefono,
        DatosDireccion direccion
) {
}
