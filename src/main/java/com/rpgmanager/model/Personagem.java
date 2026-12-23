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

    @ManyToOne //Muitosd personagens para um sistema
    @JoinColumn(name = "sistema_id", nullable = false) //Define a coluna de junção
    private SistemaRpg sistema;

    public Personagem() {
    }

    public Personagem(String nome, int nivel, int pontosVida, String classe, String raca, int classeDeArmadura) {
        this.nome = nome;
        this.nivel = nivel;
        this.pontosVida = pontosVida;
        this.classe = classe;
        this.raca = raca;
        this.classeDeArmadura = classeDeArmadura;
    }

    public int getBonusProficiencia() {
        return 2 + (Math.max(this.nivel, 1) - 1) / 4;
    }

    // Getters and Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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
}
