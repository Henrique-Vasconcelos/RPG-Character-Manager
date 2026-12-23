package com.rpgmanager.controller;

import com.rpgmanager.model.Atributos;
import com.rpgmanager.model.Personagem;
import com.rpgmanager.model.SistemaRpg;
import com.rpgmanager.repository.AtributosRepository;
import com.rpgmanager.repository.PersonagemRepository;
import com.rpgmanager.repository.SistemaRpgRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
public class PersonagemController {
    private final PersonagemRepository personagemRepository;
    private final SistemaRpgRepository sistemaRpgRepository;
    private final AtributosRepository atributosRepository;

    public PersonagemController(PersonagemRepository personagemRepository, SistemaRpgRepository sistemaRpgRepository, AtributosRepository atributosRepository) {
        this.personagemRepository = personagemRepository;
        this.sistemaRpgRepository = sistemaRpgRepository;
        this.atributosRepository = atributosRepository;
    }

    @GetMapping("/personagens")
    public String listar(Model model) {
        Personagem novo = new Personagem();
        novo.setNivel(1); // Definindo o nível inicial como 1

        model.addAttribute("personagens", personagemRepository.findAll());
        model.addAttribute("sistemas", sistemaRpgRepository.findAll());
        model.addAttribute("novoPersonagem", novo);
        return "personagens";
    }

    @PostMapping("/personagens")
    public String salvar(Personagem novoPersonagem, @RequestParam Long sistemaId) {
        // Associar o personagem ao sistema selecionado
        SistemaRpg sistema = sistemaRpgRepository.findById(sistemaId).orElseThrow(() -> new IllegalArgumentException("Sistema não encontrado"));
        novoPersonagem.setSistema(sistema);
        Personagem salvo = personagemRepository.save(novoPersonagem);

        // Criar atributos padrão para o novo personagem
        Atributos atributosIniciais = new Atributos();
        atributosIniciais.setForca(10); // Valor padrão
        atributosIniciais.setDestreza(10); // Valor padrão
        atributosIniciais.setConstituicao(10); // Valor padrão
        atributosIniciais.setInteligencia(10); // Valor padrão
        atributosIniciais.setSabedoria(10); // Valor padrão
        atributosIniciais.setCarisma(10); // Valor padrão
        atributosIniciais.setPersonagem(salvo);
        atributosRepository.save(atributosIniciais);

        return "redirect:/personagens";
    }

    @GetMapping("/personagens/{id}")
    public String abrirFicha(@PathVariable Long id, Model model) {
        Personagem personagem = personagemRepository.findById(id).orElseThrow();
        Atributos atributos = atributosRepository.findByPersonagemId(id).orElseThrow();

        model.addAttribute("personagem", personagem);
        model.addAttribute("atributos", atributos);
        return "ficha";
    }

    @PostMapping("/personagens/{id}/atualizar")
    public String atualizarFicha(@PathVariable Long id,
                                 @RequestParam int nivel,
                                 @RequestParam int pontosVida,
                                 @RequestParam int classeDeArmadura,
                                 Atributos atributosForm) {
        Personagem personagem = personagemRepository.findById(id).orElseThrow();
        personagem.setNivel(nivel);
        personagem.setPontosVida(pontosVida);
        personagem.setClasseDeArmadura(classeDeArmadura);
        personagemRepository.save(personagem);
        
        Atributos atributos = atributosRepository.findByPersonagemId(id).orElseThrow();
        atributos.setForca(atributosForm.getForca());
        atributos.setDestreza(atributosForm.getDestreza());
        atributos.setConstituicao(atributosForm.getConstituicao());
        atributos.setInteligencia(atributosForm.getInteligencia());
        atributos.setSabedoria(atributosForm.getSabedoria());
        atributos.setCarisma(atributosForm.getCarisma());
        atributosRepository.save(atributos);

        return "redirect:/personagens/" + id;
    }
    
    

}
