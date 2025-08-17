package med.vol.api.domain.usuario;

public record DatosDetalleUsuario(Long id, String email) {
    public DatosDetalleUsuario(Usuario usuario){
        this(
                usuario.getId(),
                usuario.getEmail()
        );
    }

}
