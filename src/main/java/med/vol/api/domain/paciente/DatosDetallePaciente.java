package med.vol.api.domain.paciente;

import med.vol.api.domain.direccion.Direccion;

public record DatosDetallePaciente(
        String nombre,
        String email,
        String telefono,
        String numeroIdentificacion,
        Direccion direccion

) {
    public DatosDetallePaciente(Paciente paciente) {
        this(
                paciente.getNombre(),
                paciente.getEmail(),
                paciente.getTelefono(),
                paciente.getNumeroIdentificacion(),
                paciente.getDireccion()
        );
    }
}
