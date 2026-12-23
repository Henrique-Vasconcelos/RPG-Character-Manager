package com.rpgmanager.model;

import jakarta.persistence.*;

@Entity
@Table(name = "atributos")
public class Atributos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "personagem_id", nullable = false, unique = true)
    private Personagem personagem;

    private int forca;
    private int destreza;
    private int constituicao;
    private int inteligencia;
    private int sabedoria;
    private int carisma;

    public Atributos() {
    }

    public Atributos(int forca, int destreza, int constituicao, int inteligencia, int sabedoria, int carisma) {
        this.forca = forca;
        this.destreza = destreza;
        this.constituicao = constituicao;
        this.inteligencia = inteligencia;
        this.sabedoria = sabedoria;
        this.carisma = carisma;
    }

        public int calcularModificador(int valor) {
        return Math.floorDiv(valor - 10, 2);
    }

    public int getModificadorPorSigla(String sigla) {
        return switch (sigla) {
            case "FOR" -> calcularModificador(forca);
            case "DES" -> calcularModificador(destreza);
            case "CON" -> calcularModificador(constituicao);
            case "INT" -> calcularModificador(inteligencia);
            case "SAB" -> calcularModificador(sabedoria);
            case "CAR" -> calcularModificador(carisma);
            default -> 0;
        };
    }

    public String formatarModificador(int valor) {
        int mod = calcularModificador(valor);
        return mod >= 0 ? "+" + mod : String.valueOf(mod);
    }


    // Getters e Setters
    public Personagem getPersonagem() {
        return personagem;
    }

    public void setPersonagem(Personagem personagem) {
        this.personagem = personagem;
    }

    public int getForca() {
        return forca;
    }

    public void setForca(int forca) {
        this.forca = forca;
    }

    public int getDestreza() {
        return destreza;
    }

    public void setDestreza(int destreza) {
        this.destreza = destreza;
    }

    public int getConstituicao() {
        return constituicao;
    }

    public void setConstituicao(int constituicao) {
        this.constituicao = constituicao;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public void setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
    }

    public int getSabedoria() {
        return sabedoria;
    }

    public void setSabedoria(int sabedoria) {
        this.sabedoria = sabedoria;
    }

    public int getCarisma() {
        return carisma;
    }

    public void setCarisma(int carisma) {
        this.carisma = carisma;
    }

}
