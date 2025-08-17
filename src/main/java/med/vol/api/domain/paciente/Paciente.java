package med.vol.api.domain.paciente;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.vol.api.domain.direccion.Direccion;

@Table(name = "pacientes")
@Entity(name = "Paciente")
@AllArgsConstructor
@Getter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Paciente {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;
        private boolean activo;
        private String nombre;
        @Column(unique = true)
        private String email;
        private String numeroIdentificacion;
        private String telefono;
        @Embedded
        Direccion direccion;

        public Paciente(DatosRegistroPaciente datos) {
            this.activo = true;
            this.nombre = datos.nombre();
            this.email = datos.email();
            this.numeroIdentificacion = datos.numero_identificacion();
            this.telefono = datos.telefono();
            this.direccion = new Direccion(datos.direccion());
        }

    public void actualizarPaciente(@Valid putPaciente datos) {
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
