package br.ufrb.imd.web2.atividade;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoControoler {

    @GetMapping
    public String listar() {
        return "Lista de produtos (rota pública)";
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String deletar(@PathVariable Long id) {
        return "Produto: "+ id + "deletado!";
    }
}
