package med.vol.api.direccion;

import jakarta.persistence.Embeddable;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.vol.api.medico.putMedico;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class Direccion {
    private String calle;
    private String numero;
    private String complemento;
    private String colonia;
    private String ciudad;
    private String codigo_postal;
    private String estado;

    public Direccion(DatosDireccion datos) {
        this.calle = datos.calle();
        this.numero = datos.numero();
        this.complemento = datos.complemento();
        this.colonia = datos.colonia();
        this.ciudad = datos.ciudad();
        this.codigo_postal = datos.codigo_postal();
        this.estado = datos.estado();

    }

    public void actualizarDireccion(@Valid DatosDireccion datos) {
        if (datos.calle() != null){
            this.calle = datos.calle();
        }
        if (datos.numero() != null){
            this.numero = datos.numero();
        }
        if (datos.complemento() != null){
            this.complemento = datos.complemento();
        }

        if (datos.colonia() != null){
            this.colonia = datos.colonia();
        }

        if (datos.ciudad() != null){
            this.ciudad = datos.ciudad();
        }

        if (datos.codigo_postal() != null){
            this.codigo_postal = datos.codigo_postal();
        }

        if (datos.estado() != null){
            this.estado = datos.estado();
        }

    }

}
