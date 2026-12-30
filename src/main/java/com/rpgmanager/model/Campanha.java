package com.rpgmanager.model;

import jakarta.persistence.*;

@Entity
@Table(name = "campanhas")
public class Campanha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(nullable = false, unique = true, length = 20)
    private String codigoConvite;

    @ManyToOne
    @JoinColumn(name = "mestre_id", nullable = false)
    private Usuario mestre;

    public Campanha() {
    }

    public Campanha(String nome, String descricao, String codigoConvite, Usuario mestre) {
        this.nome = nome;
        this.descricao = descricao;
        this.codigoConvite = codigoConvite;
        this.mestre = mestre;
    }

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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCodigoConvite() {
        return codigoConvite;
    }

    public void setCodigoConvite(String codigoConvite) {
        this.codigoConvite = codigoConvite;
    }

    public Usuario getMestre() {
        return mestre;
    }

    public void setMestre(Usuario mestre) {
        this.mestre = mestre;
    }

    // Getters and Setters
    

}
