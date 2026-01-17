package com.tfg.clinica.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PanelController {

    @GetMapping("/admin")
    public String admin() {
        return "admin";
    }

    @GetMapping("/staff")
    public String staff() {
        return "staff";
    }

    @GetMapping("/dueno")
    public String dueno() {
        return "dueno";
    }
}
