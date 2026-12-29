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
    private boolean resistenciaForca;
    private boolean resistenciaDestreza;
    private boolean resistenciaConstituicao;
    private boolean resistenciaInteligencia;
    private boolean resistenciaSabedoria;
    private boolean resistenciaCarisma;

    public Atributos() {
    }

    public Atributos(int forca, int destreza, int constituicao, int inteligencia, int sabedoria, int carisma, boolean resistenciaForca, boolean resistenciaDestreza, boolean resistenciaConstituicao,
                     boolean resistenciaInteligencia, boolean resistenciaSabedoria, boolean resistenciaCarisma) {
        this.forca = forca;
        this.destreza = destreza;
        this.constituicao = constituicao;
        this.inteligencia = inteligencia;
        this.sabedoria = sabedoria;
        this.carisma = carisma;
        this.resistenciaForca = resistenciaForca;
        this.resistenciaDestreza = resistenciaDestreza;
        this.resistenciaConstituicao = resistenciaConstituicao;
        this.resistenciaInteligencia = resistenciaInteligencia;
        this.resistenciaSabedoria = resistenciaSabedoria;
        this.resistenciaCarisma = resistenciaCarisma;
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

     public boolean isResistenciaProficiente(String sigla) {
        return switch (sigla) {
            case "FOR" -> resistenciaForca;
            case "DES" -> resistenciaDestreza;
            case "CON" -> resistenciaConstituicao;
            case "INT" -> resistenciaInteligencia;
            case "SAB" -> resistenciaSabedoria;
            case "CAR" -> resistenciaCarisma;
            default -> false;
        };
    }

    public String formatarResistencia(String sigla, int bonusProficiencia) {
        int total = getModificadorPorSigla(sigla)
                + (isResistenciaProficiente(sigla) ? bonusProficiencia : 0);
        return total >= 0 ? "+" + total : String.valueOf(total);
    }

    public double getCapacidadeCargaKg(){
        return this.forca * 7.5;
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

    public boolean isResistenciaForca() {
        return resistenciaForca;
    }

    public void setResistenciaForca(boolean resistenciaForca) {
        this.resistenciaForca = resistenciaForca;
    }

    public boolean isResistenciaDestreza() {
        return resistenciaDestreza;
    }

    public void setResistenciaDestreza(boolean resistenciaDestreza) {
        this.resistenciaDestreza = resistenciaDestreza;
    }

    public boolean isResistenciaConstituicao() {
        return resistenciaConstituicao;
    }

    public void setResistenciaConstituicao(boolean resistenciaConstituicao) {
        this.resistenciaConstituicao = resistenciaConstituicao;
    }

    public boolean isResistenciaInteligencia() {
        return resistenciaInteligencia;
    }

    public void setResistenciaInteligencia(boolean resistenciaInteligencia) {
        this.resistenciaInteligencia = resistenciaInteligencia;
    }

    public boolean isResistenciaSabedoria() {
        return resistenciaSabedoria;
    }

    public void setResistenciaSabedoria(boolean resistenciaSabedoria) {
        this.resistenciaSabedoria = resistenciaSabedoria;
    }

    public boolean isResistenciaCarisma() {
        return resistenciaCarisma;
    }

    public void setResistenciaCarisma(boolean resistenciaCarisma) {
        this.resistenciaCarisma = resistenciaCarisma;
    }
    

}
