package com.rpgmanager.controller;

import com.rpgmanager.repository.SistemaRpgRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SistemRpgController {

    private final SistemaRpgRepository repository;

    public SistemRpgController(SistemaRpgRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/sistemas")
    public String listar(Model model) {
        model.addAttribute("sistemas", repository.findAll());
        return "sistemas";
    }

}
