package med.vol.api.domain.medico;

import med.vol.api.domain.direccion.Direccion;

public record DatosDetalleMedico(
        Long id,
        String nombre,
        String email,
        String cedula_profesional,
        Especialidad especialidad,
        Direccion direccion
) {
    public DatosDetalleMedico(Medico medico) {
        this(
                medico.getId(),
                medico.getNombre(),
                medico.getEmail(),
                medico.getCedula_profesional(),
                medico.getEspecialidad(),
                medico.getDireccion()
        );
    }
}
