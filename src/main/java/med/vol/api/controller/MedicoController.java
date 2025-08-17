package med.vol.api.controller;

import jakarta.validation.Valid;
import med.vol.api.domain.medico.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;


@RestController
@RequestMapping("/medicos")
public class MedicoController {


    @Autowired
    private MedicoRepository medicoRepository;

    @Transactional
    @PostMapping
    public ResponseEntity registroMedico(@RequestBody @Valid DatosRegistroMedico datos, UriComponentsBuilder uriComponentBuilder){
        var medico = new Medico(datos);
        medicoRepository.save(medico);
        var uri = uriComponentBuilder.path("medicos/{id}").buildAndExpand(medico.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosDetalleMedico(medico));
    }

    //TODOS LOS MEDICOS
    @GetMapping
    public ResponseEntity<Page<getMedico>> listar(@PageableDefault(size = 10, sort = {"nombre"}) Pageable paginacion){
        var page = medicoRepository.findAllByActivoTrue(paginacion).map(getMedico::new);
        return ResponseEntity.ok(page);

    }
    // UN SOLO MEDICO
    @GetMapping("/{id}")
    public ResponseEntity detalle(@PathVariable Long id){
        var medico = medicoRepository.getReferenceById(id);

        return ResponseEntity.ok(new DatosDetalleMedico(medico));
    }

    @Transactional
    @PutMapping
    public ResponseEntity actualizar(@RequestBody @Valid putMedico datos){
        var medico = medicoRepository.getReferenceById(datos.id());
        medico.actualizarMedico(datos);
        return ResponseEntity.ok(new DatosDetalleMedico(medico));
        //con esto al realizarse correctamente la actualizacon devuelve una respuesta con TODOS los datos del medico
    }

    //EXCLUSION LOGICA
    @Transactional
    @DeleteMapping("/{id}")
     public ResponseEntity eliminar(@PathVariable Long id){
        var medico = medicoRepository.getReferenceById(id);
        medico.eliminar(id);
        return ResponseEntity.noContent().build(); //DE ESTA FORMA SE LOGRA ESTADARIZAR LA RESPUESTA DEL SERVIDOR CON UN
        // 204 NO CONTENT (FUE SATISFACTORIA LA OPERACION)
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
