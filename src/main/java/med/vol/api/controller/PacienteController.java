package med.vol.api.controller;

import jakarta.validation.Valid;
import med.vol.api.domain.paciente.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroPaciente datos, UriComponentsBuilder uriComponentBuilder) {
        var paciente = new Paciente(datos);
        repository.save(paciente);

        var uri = uriComponentBuilder.path("/pacientes{id}").buildAndExpand(paciente.getId()).toUri();

        return ResponseEntity.created(uri).body(new DatosDetallePaciente(paciente));
    }


    //TODOS LOS PACIENTES
    @GetMapping
    public ResponseEntity<Page<getPaciente>> listar(@PageableDefault(size = 10, sort = {"nombre"}) Pageable paginacion){
        var page = repository.findAllByActivoTrue(paginacion).map(getPaciente::new);
        return ResponseEntity.ok(page);
    }

    //UN SOLO PACIENTE
    @GetMapping("/{id}")
    public ResponseEntity detalle(@PathVariable Long id){
        var paciente = repository.getReferenceById(id);

        return ResponseEntity.ok(new DatosDetallePaciente(paciente));
    }

    @Transactional
    @PutMapping
    public ResponseEntity actualizar(@RequestBody @Valid putPaciente datos){
        var paciente = repository.getReferenceById(datos.id());
        paciente.actualizarPaciente(datos);
        return ResponseEntity.ok(new DatosDetallePaciente(paciente));
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity eliminar(@PathVariable Long id){
        var paciente = repository.getReferenceById(id);
        paciente.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
