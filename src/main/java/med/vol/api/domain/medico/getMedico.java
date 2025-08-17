package med.vol.api.domain.medico;

public record getMedico(
        String nombre,
        String email,
        String cedula_profesional,
        Especialidad especialidad
) {
    public getMedico(Medico medico) {
        this(
                medico.getNombre(),
                medico.getEmail(),
                medico.getCedula_profesional(),
                medico.getEspecialidad());
    }
}
