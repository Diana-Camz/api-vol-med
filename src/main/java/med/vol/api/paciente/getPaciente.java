package med.vol.api.paciente;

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
