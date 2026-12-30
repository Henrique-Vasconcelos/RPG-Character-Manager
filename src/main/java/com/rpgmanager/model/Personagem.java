package com.rpgmanager.model;

import jakarta.persistence.*;

@Entity
@Table(name = "personagens")

public class Personagem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    private int nivel;
    private int pontosVida;
    private String classe;
    private String raca;
    private int classeDeArmadura;
    private int pontosVidaMaximos;
    private String deslocamento;
    private int sucessosMorte;
    private int falhasMorte;

    @ManyToOne //Muitosd personagens para um sistema
    @JoinColumn(name = "sistema_id", nullable = false) //Define a coluna de junção
    private SistemaRpg sistema;

    @Column(length = 500)
    private String fotoUrl;

    @ManyToOne
    @JoinColumn(name = "usuario_id") // Opcional por enquanto para não dar conflito com o Thorin já salvo no banco
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "campanha_id") // Opcional: personagem pode existir sem campanha ainda
    private Campanha campanha;

    public Personagem() {
    }

    public Personagem(String nome, int nivel, int pontosVida, String classe, String raca, int classeDeArmadura, int pontosVidaMaximos, String deslocamento, String fotoUrl, int sucessosMorte, int falhasMorte, Usuario usuario, Campanha campanha) {
        this.nome = nome;
        this.nivel = nivel;
        this.pontosVida = pontosVida;
        this.classe = classe;
        this.raca = raca;
        this.pontosVidaMaximos = pontosVidaMaximos;
        this.deslocamento = deslocamento;
        this.classeDeArmadura = classeDeArmadura;
        this.fotoUrl = fotoUrl;
        this.sucessosMorte = sucessosMorte;
        this.falhasMorte = falhasMorte;
        this.usuario = usuario;
        this.campanha = campanha;
    }

    public int getBonusProficiencia() {
        return 2 + (Math.max(this.nivel, 1) - 1) / 4;
    }
        public int getPorcentagemVida() {
        if (this.pontosVidaMaximos <= 0) {
            return this.pontosVida > 0 ? 100 : 0;
        }
        int pct = (this.pontosVida * 100) / this.pontosVidaMaximos;
        return Math.max(0, Math.min(pct, 100)); // Mantém sempre entre 0 e 100
    }

    public String getCorBarraVida() {
        return getPorcentagemVida() <= 20 ? "bg-danger" : "bg-success";
    }

    // Getters and Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPontosVidaMaximos() {
        return pontosVidaMaximos;
    }

    public void setPontosVidaMaximos(int pontosVidaMaximos) {
        this.pontosVidaMaximos = pontosVidaMaximos;
    }

    public String getDeslocamento() {
        return deslocamento;
    }

    public void setDeslocamento(String deslocamento) {
        this.deslocamento = deslocamento;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getPontosVida() {
        return pontosVida;
    }

    public void setPontosVida(int pontosVida) {
        this.pontosVida = pontosVida;
    }

    public int getClasseDeArmadura() {
        return classeDeArmadura;
    }

    public void setClasseDeArmadura(int classeDeArmadura) {
        this.classeDeArmadura = classeDeArmadura;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public SistemaRpg getSistema() {
        return sistema;
    }

    public void setSistema(SistemaRpg sistema) {
        this.sistema = sistema;
    }

    public String getFotoUrl() {
        return fotoUrl;
    }

    public void setFotoUrl(String fotoUrl) {
        this.fotoUrl = fotoUrl;
    }

    public int getSucessosMorte() {
        return sucessosMorte;
    }

    public void setSucessosMorte(int sucessosMorte) {
        this.sucessosMorte = sucessosMorte;
    }

    public int getFalhasMorte() {
        return falhasMorte;
    }

    public void setFalhasMorte(int falhasMorte) {
        this.falhasMorte = falhasMorte;
    }
    
}
