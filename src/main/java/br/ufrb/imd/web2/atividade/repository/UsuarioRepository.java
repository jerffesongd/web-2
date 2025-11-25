package br.ufrb.imd.web2.atividade.repository;

import br.ufrb.imd.web2.atividade.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    public Optional<Usuario> findByUsername(String userName);

}
