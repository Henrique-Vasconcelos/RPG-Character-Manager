package com.rpgmanager.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pericias")
public class Pericia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 60)
    private String nome;

    @Column (nullable = false, length = 10)
    private String atributoBase;

    private boolean proficiente;

    @ManyToOne
    @JoinColumn(name = "personagem_id", nullable = false)
    private Personagem personagem;

    public Pericia() {
    }

    public Pericia(String nome, String atributoBase, boolean proficiente, Personagem personagem) {
        this.nome = nome;
        this.atributoBase = atributoBase;
        this.proficiente = proficiente;
        this.personagem = personagem;
    }

    public String formatarBonus(Atributos atributos, int bonusProficiencia) {
        int total = atributos.getModificadorPorSigla(this.atributoBase) +
        (this.proficiente ? bonusProficiencia : 0);
        return total >= 0 ? "+" + total : String.valueOf(total);
    }
    
    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAtributoBase() {
        return atributoBase;
    }

    public void setAtributoBase(String atributoBase) {
        this.atributoBase = atributoBase;
    }

    public boolean isProficiente() {
        return proficiente;
    }

    public void setProficiente(boolean proficiente) {
        this.proficiente = proficiente;
    }

    public Personagem getPersonagem() {
        return personagem;
    }

    public void setPersonagem(Personagem personagem) {
        this.personagem = personagem;
    }    
}
