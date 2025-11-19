package br.ufrb.imd.web2.atividade.repository;

import br.ufrb.imd.web2.atividade.model.Permissao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissaoRepository  extends JpaRepository<Permissao, Long> {}