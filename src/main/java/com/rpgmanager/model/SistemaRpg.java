package com.rpgmanager.model;

import jakarta.persistence.*;

@Entity //marca a classe como uma tabela no banco de dados
@Table(name = "sistemas_rpg") //Define o nome da tabela no banco de dados
public class SistemaRpg {
    @Id  //marca o atributo como chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) //AUTO_INCREMENT no banco de dados
    private Long id;

    @Column(nullable = false, length = 100) //NOT NULL, VARCHAR(100)
    private String nome;

    @Column(columnDefinition = "TEXT") //Define o tipo da coluna como TEXT
    private String descricao;

    //o JPA exige um construtor sem argumentos para instanciar a entidade
    public SistemaRpg() {
    }
    //Gera getters e setters para os atributos da classe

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
    
}
