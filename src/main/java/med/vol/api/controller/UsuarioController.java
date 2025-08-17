package med.vol.api.controller;

import jakarta.validation.Valid;
import med.vol.api.domain.usuario.DatosDetalleUsuario;
import med.vol.api.domain.usuario.DatosRegistroUsuario;
import med.vol.api.domain.usuario.Usuario;
import med.vol.api.domain.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioRepository usuarioRepository;
    private PasswordEncoder contrasena;

    public UsuarioController(UsuarioRepository repository, PasswordEncoder contrasena ){
        this.usuarioRepository = repository;
        this.contrasena = contrasena;
    }

    @Transactional
    @PostMapping
   public ResponseEntity registroUsuario(@RequestBody @Valid DatosRegistroUsuario datos, UriComponentsBuilder uriComponentBuilder){
        var contrasenaEncriptada = contrasena.encode(datos.contrasena());
        var usuario = new Usuario(datos.email(), contrasenaEncriptada);
        usuarioRepository.save(usuario);
        var uri = uriComponentBuilder.path("usuarios/{id}").buildAndExpand(usuario.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosDetalleUsuario(usuario));
    }


}
