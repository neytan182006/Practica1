package com.practica01.controller;

import com.practica01.service.SuculentaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    // Las últimas versiones de Spring, recomiendan utilizar final y constructor en lugar de @Autowired
    private final SuculentaService suculentaService;

    // (Spring inyecta automáticamente)
    public IndexController(SuculentaService suculentaService) {
        this.suculentaService = suculentaService;
    }

    @GetMapping("/")
    public String cargarPaginaInicio(Model model) {
        var lista = suculentaService.getSuculentas(true);
        model.addAttribute("suculentas", lista);
        return "/index";
    }
}
