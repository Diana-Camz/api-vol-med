package med.vol.api.domain.medico;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.vol.api.domain.direccion.Direccion;

@Table(name = "medicos")
@Entity(name = "Medico")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Medico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private boolean activo;
    private String nombre;
    @Column(unique = true)
    private String email;
    private String cedula_profesional;
    private String telefono;
    @Enumerated(EnumType.STRING)
    private Especialidad especialidad;
    @Embedded
    Direccion direccion;

    public Medico(DatosRegistroMedico datos) {
        this.activo = true;
        this.nombre = datos.nombre();
        this.email = datos.email();
        this.cedula_profesional = datos.cedula_profesional();
        this.telefono = datos.telefono();
        this.especialidad = datos.especialidad();
        this.direccion = new Direccion(datos.direccion());
    }

    public void actualizarMedico(@Valid putMedico datos) {
        if (datos.nombre() != null){
            this.nombre = datos.nombre();
        }

        if (datos.telefono() != null){
            this.telefono = datos.telefono();
        }

        if (datos.direccion() != null){
            this.direccion.actualizarDireccion(datos.direccion());
        }

    }

    public void eliminar(Long id) {
        this.activo = false;
    }
}
