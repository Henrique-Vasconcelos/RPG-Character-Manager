package com.rpgmanager.controller;

import com.rpgmanager.repository.SistemaRpgRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.rpgmanager.model.SistemaRpg;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/sistemas")
@Controller
public class SistemRpgController {
    @GetMapping
    public String listarSistemas(Model model) {
        model.addAttribute("sistemas", repository.findAll());
        model.addAttribute("novoSistema", new SistemaRpg()); //objeto vazio para o formulário
        return "sistemas";
    }

    @PostMapping
    public String salvar(SistemaRpg novoSistema) {
        repository.save(novoSistema);
        return "redirect:/sistemas";
    }

    private final SistemaRpgRepository repository;

    public SistemRpgController(SistemaRpgRepository repository) {
        this.repository = repository;
    }
}
