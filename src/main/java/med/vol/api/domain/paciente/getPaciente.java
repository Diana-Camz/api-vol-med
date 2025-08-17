package med.vol.api.domain.paciente;

public record getPaciente(
        String nombre,
        String email,
        String numeroIdentificacion

) {
    public getPaciente(Paciente paciente) {
        this(
            paciente.getNombre(),
            paciente.getEmail(),
            paciente.getNumeroIdentificacion()
    );
    }
}
