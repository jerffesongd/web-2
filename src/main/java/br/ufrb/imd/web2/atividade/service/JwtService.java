package br.ufrb.imd.web2.atividade.service;

import br.ufrb.imd.web2.atividade.model.Permissao;
import br.ufrb.imd.web2.atividade.model.Usuario;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class JwtService {

    private final String SECRET = "cAE6l7EMGfqi0yIOurZXmRNI79Y7KpGrnqMOsgBYcVz";

    public String gerarToken(Usuario usuario) {

        List<String> roles = usuario.getPermissoes()
                .stream().map(Permissao::getNome).toList();

        return Jwts.builder()
                .setSubject(usuario.getUsername())
                .claim("permissoes", roles)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30))
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }

    public String extrairUsuario(String token) {
        return Jwts.parser().setSigningKey(SECRET)
                .parseClaimsJws(token)
                .getBody().getSubject();
    }
}
