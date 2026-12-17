package br.com.filmeshd.filmes_api.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SecurityController {

    @GetMapping("/login")
    public String login() {
        System.out.println("ENTROU NA PAGINA DE LOGIN ATRAVES DO CONTROLLER");
        return "login";
    }

    @GetMapping("/admin")
    public String admin() {
        System.out.println("ADMIN PELO CONTROLLER");
        return "admin";
    }

    @GetMapping("/admin/admin-interno")
    public String adminInterno() {
        return "admInterno";
    }

    @GetMapping("/usuarios")
    public String usuario() {
        return "usuario";
    }

    @GetMapping("/publico")
    public String publico() {
        return "publico";
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }

}
