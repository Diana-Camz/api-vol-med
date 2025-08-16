package med.vol.api.controller;

import jakarta.validation.Valid;
import med.vol.api.paciente.putPaciente;
import med.vol.api.paciente.getPaciente;
import med.vol.api.paciente.DatosRegistroPaciente;
import med.vol.api.paciente.Paciente;
import med.vol.api.paciente.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteRepository repository;

    @PostMapping
    @Transactional
    public void registrar(@RequestBody @Valid DatosRegistroPaciente datos) {
        repository.save(new Paciente(datos));
    }

    @GetMapping
    public Page<getPaciente> listar(@PageableDefault(size = 10, sort = {"nombre"}) Pageable paginacion){
        return repository.findAllByActivoTrue(paginacion).map(getPaciente::new);
    }

    @Transactional
    @PutMapping
    public void actualizar(@RequestBody @Valid putPaciente datos){
        var paciente = repository.getReferenceById(datos.id());
        paciente.actualizarPaciente(datos);
    }

    @Transactional
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        var paciente = repository.getReferenceById(id);
        paciente.eliminar(id);
    }
}
