package com.rpgmanager.controller;

import com.rpgmanager.model.Atributos;
import com.rpgmanager.model.Pericia;
import com.rpgmanager.model.Personagem;
import com.rpgmanager.model.SistemaRpg;
import com.rpgmanager.repository.AtributosRepository;
import com.rpgmanager.repository.PersonagemRepository;
import com.rpgmanager.repository.SistemaRpgRepository;
import com.rpgmanager.repository.PericiaRepository;
import com.rpgmanager.repository.ItemInventarioRepository;
import com.rpgmanager.model.ItemInventario;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.transaction.annotation.Transactional;



@Controller
public class PersonagemController {
    private final PersonagemRepository personagemRepository;
    private final SistemaRpgRepository sistemaRpgRepository;
    private final AtributosRepository atributosRepository;
    private final PericiaRepository periciaRepository;
    private final ItemInventarioRepository itemInventarioRepository;

    public PersonagemController(PersonagemRepository personagemRepository, SistemaRpgRepository sistemaRpgRepository, AtributosRepository atributosRepository, PericiaRepository periciaRepository, ItemInventarioRepository itemInventarioRepository) {
        this.personagemRepository = personagemRepository;
        this.sistemaRpgRepository = sistemaRpgRepository;
        this.atributosRepository = atributosRepository;
        this.periciaRepository = periciaRepository;
        this.itemInventarioRepository = itemInventarioRepository;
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
            if (novoPersonagem.getPontosVidaMaximos() <= 0) {
            novoPersonagem.setPontosVidaMaximos(novoPersonagem.getPontosVida());
        }
        if (novoPersonagem.getDeslocamento() == null || novoPersonagem.getDeslocamento().isBlank()) {
            novoPersonagem.setDeslocamento("9m");
        }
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

        criarPericiasPadraoDnd(salvo); // Criar perícias padrão para o novo personagem

        return "redirect:/personagens";
    }

    @GetMapping("/personagens/{id}")
    public String abrirFicha(@PathVariable Long id, Model model) {
        Personagem personagem = personagemRepository.findById(id).orElseThrow();
        if (personagem.getPontosVidaMaximos() <= 0) {
            personagem.setPontosVidaMaximos(personagem.getPontosVida());
        }
        if (personagem.getDeslocamento() == null || personagem.getDeslocamento().isBlank()) {
            personagem.setDeslocamento("9m");
        }
        Atributos atributos = atributosRepository.findByPersonagemId(id).orElseThrow();
                List<Pericia> pericias = periciaRepository.findByPersonagemId(id);
        
                List<ItemInventario> inventario = itemInventarioRepository.findByPersonagemId(id);
        double pesoTotal = inventario.stream()
                .mapToDouble(ItemInventario::getPesoTotal)
                .sum();
        ItemInventario novoItem = new ItemInventario();
        novoItem.setQuantidade(1);

        double cargaMaxima = atributos.getCapacidadeCargaKg();
        int porcentagemCarga = cargaMaxima > 0 ? (int) Math.min((pesoTotal * 100) / cargaMaxima, 100) : 0;
        boolean sobrecarregado = pesoTotal > cargaMaxima;

        model.addAttribute("cargaMaxima", cargaMaxima);
        model.addAttribute("porcentagemCarga", porcentagemCarga);
        model.addAttribute("sobrecarregado", sobrecarregado);

        model.addAttribute("inventario", inventario);
        model.addAttribute("pesoTotal", pesoTotal);
        model.addAttribute("novoItem", novoItem);

        model.addAttribute("pericias", pericias);
        model.addAttribute("personagem", personagem);
        model.addAttribute("atributos", atributos);
        
        return "ficha";
    }

    @PostMapping("/personagens/{id}/atualizar")
    public String atualizarFicha(@PathVariable Long id,
                                 @RequestParam int nivel,
                                 @RequestParam int pontosVida,
                                 @RequestParam int classeDeArmadura,
                                 @RequestParam (required = false) List<Long> periciasProficientesIds,
                                 Atributos atributosForm,
                                 @RequestParam int pontosVidaMaximos,
                                 @RequestParam String deslocamento,
                                 @RequestParam(required = false) String fotoUrl,
                                 @RequestParam(required = false) List<Integer> sucessosMorteCheck,
                                 @RequestParam(required = false) List<Integer> falhasMorteCheck) {
        Personagem personagem = personagemRepository.findById(id).orElseThrow();
        personagem.setNivel(nivel);
        personagem.setPontosVida(pontosVida);
        personagem.setClasseDeArmadura(classeDeArmadura);
        personagem.setPontosVidaMaximos(pontosVidaMaximos);
        personagem.setDeslocamento(deslocamento);
        personagem.setFotoUrl(fotoUrl);
        int sucessos = sucessosMorteCheck != null ? Math.min(sucessosMorteCheck.size(), 3) : 0;
        int falhas = falhasMorteCheck != null ? Math.min(falhasMorteCheck.size(), 3) : 0;
        personagem.setSucessosMorte(sucessos);
        personagem.setFalhasMorte(falhas);
        personagemRepository.save(personagem);
        
        Atributos atributos = atributosRepository.findByPersonagemId(id).orElseThrow();
        atributos.setForca(atributosForm.getForca());
        atributos.setDestreza(atributosForm.getDestreza());
        atributos.setConstituicao(atributosForm.getConstituicao());
        atributos.setInteligencia(atributosForm.getInteligencia());
        atributos.setSabedoria(atributosForm.getSabedoria());
        atributos.setCarisma(atributosForm.getCarisma());
        atributos.setResistenciaForca(atributosForm.isResistenciaForca());
        atributos.setResistenciaDestreza(atributosForm.isResistenciaDestreza());
        atributos.setResistenciaConstituicao(atributosForm.isResistenciaConstituicao());
        atributos.setResistenciaInteligencia(atributosForm.isResistenciaInteligencia());
        atributos.setResistenciaSabedoria(atributosForm.isResistenciaSabedoria());
        atributos.setResistenciaCarisma(atributosForm.isResistenciaCarisma());
        atributosRepository.save(atributos);

        List<Pericia> pericias = periciaRepository.findByPersonagemId(id);
        for (Pericia p : pericias) {
            boolean marcada = periciasProficientesIds != null && periciasProficientesIds.contains(p.getId());
            p.setProficiente(marcada);
        }
        periciaRepository.saveAll(pericias);

        

        return "redirect:/personagens/" + id;
    }

        private List<Pericia> criarPericiasPadraoDnd(Personagem personagem) {
        List<Pericia> lista = List.of(
            new Pericia("Acrobacia", "DES", false, personagem),
            new Pericia("Arcanismo", "INT", false, personagem),
            new Pericia("Atletismo", "FOR", false, personagem),
            new Pericia("Atuação", "CAR", false, personagem),
            new Pericia("Enganação", "CAR", false, personagem),
            new Pericia("Furtividade", "DES", false, personagem),
            new Pericia("História", "INT", false, personagem),
            new Pericia("Intimidação", "CAR", false, personagem),
            new Pericia("Intuição", "SAB", false, personagem),
            new Pericia("Investigação", "INT", false, personagem),
            new Pericia("Lidar com Animais", "SAB", false, personagem),
            new Pericia("Medicina", "SAB", false, personagem),
            new Pericia("Natureza", "INT", false, personagem),
            new Pericia("Percepção", "SAB", false, personagem),
            new Pericia("Persuasão", "CAR", false, personagem),
            new Pericia("Prestidigitação", "DES", false, personagem),
            new Pericia("Religião", "INT", false, personagem),
            new Pericia("Sobrevivência", "SAB", false, personagem)
        );
        return periciaRepository.saveAll(lista);
    }

        @PostMapping("/personagens/{id}/inventario")
    public String adicionarItem(@PathVariable Long id, ItemInventario novoItem) {
        Personagem personagem = personagemRepository.findById(id).orElseThrow();
        // Importante: zera o id porque o Spring tenta copiar o {id} da URL para o objeto
        novoItem.setId(null);
        novoItem.setPersonagem(personagem);
        itemInventarioRepository.save(novoItem);
        return "redirect:/personagens/" + id;
    }

    @PostMapping("/personagens/{id}/inventario/{itemId}/remover")
    public String removerItem(@PathVariable Long id, @PathVariable Long itemId) {
        itemInventarioRepository.deleteById(itemId);
        return "redirect:/personagens/" + id;
    }

    @Transactional
    @PostMapping("/personagens/{id}/excluir")
    public String excluir(@PathVariable Long id) {
        atributosRepository.findByPersonagemId(id).ifPresent(atributosRepository::delete);
        periciaRepository.deleteAll(periciaRepository.findByPersonagemId(id));
        itemInventarioRepository.deleteAll(itemInventarioRepository.findByPersonagemId(id));
        personagemRepository.deleteById(id);
        return "redirect:/personagens";
    }
}
