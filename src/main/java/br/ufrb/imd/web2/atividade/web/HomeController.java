package br.ufrb.imd.web2.atividade.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home() {
        return "home"; // retorna /templates/home.html (Thymeleaf)
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
