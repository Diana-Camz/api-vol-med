package med.vol.api.controller;

import jakarta.validation.Valid;
import med.vol.api.medico.DatosRegistroMedico;
import med.vol.api.medico.Medico;
import med.vol.api.medico.MedicoRepository;
import med.vol.api.medico.getMedico;
import med.vol.api.medico.putMedico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/medicos")
public class MedicoController {


    @Autowired
    private MedicoRepository medicoRepository;

    @Transactional
    @PostMapping
    public void registroMedico(@RequestBody @Valid DatosRegistroMedico datos){
        medicoRepository.save(new Medico(datos));
    }

    @GetMapping
    public Page<getMedico> listar(@PageableDefault(size = 10, sort = {"nombre"}) Pageable paginacion){
        return medicoRepository.findAllByActivoTrue(paginacion).map(getMedico::new);
    }

    @Transactional
    @PutMapping
    public void actualizar(@RequestBody @Valid putMedico datos){
        var medico = medicoRepository.getReferenceById(datos.id());
        medico.actualizarMedico(datos);
    }
    //EXCLUSION LOGICA
    @Transactional
    @DeleteMapping("/{id}")
     public void eliminar(@PathVariable Long id){
        var medico = medicoRepository.getReferenceById(id);
        medico.eliminar(id);
    }


    /*
    @Transactional
    @DeleteMapping("{/id}")
    * public void eliminar(@PathVariable Long id){
    medicoRepository.deleteById(id)
    * }
    //EXCLUSION FISICA
    --> este metodo realmente elimina una fila en la base de datos, pero muchas veces por el bien de la aplicacion hay
    informaciones que no se borran, solo se desactivan, como en el caso de los medico en esta app.

    * */
    /*
    public List<getMedico> listar() {
       return medicoRepository.findAll().stream() //SE CONVIERTE A STREAM PARA QUE PUEDA SER MAPEADO
               .map(getMedico::new)
               .toList(); //UNA VEZ MAPEADO Y CREADO EL NUEVO DTO SE VUELVE A CONVERTIR EN UNA LISTA PARA QUE SEA MOSTRADO
    }

    -> ESTA ES UNA FORMA DE DEVOLVER LOS DATOS DE LA BD SOLO QUE DEVUELVE ABSOLUTAMENTE TODOS EN UNA LISTA(LIST), LO QUE PUEDE SER
    CONTRAPRODUCENTE,
    */

}
