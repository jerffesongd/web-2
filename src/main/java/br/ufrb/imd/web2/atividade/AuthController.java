package br.ufrb.imd.web2.atividade;

import br.ufrb.imd.web2.atividade.model.Usuario;
import br.ufrb.imd.web2.atividade.repository.UsuarioRepository;
import br.ufrb.imd.web2.atividade.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtService jwt;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario dto) {

        var auth = new UsernamePasswordAuthenticationToken(
                dto.getUsername(), dto.getPassword());

        var autenticado = authManager.authenticate(auth);

        Usuario usuario = (Usuario) autenticado.getPrincipal();

        String token = jwt.gerarToken(usuario);

        return ResponseEntity.ok(token);
    }
}
