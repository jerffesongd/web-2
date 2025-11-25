package br.ufrb.imd.web2.atividade;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/publico")
public class PublicControler {

    @GetMapping("")
    String index() {
        return "publico";
    }
}
