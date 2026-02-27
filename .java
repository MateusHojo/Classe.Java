package com.sgp.modelos;  

public class Comida {
    
    private String nome; 
    private String tipo; 
    private int preço;


    public Comida(String nome, String tipo, int preço) {
        this.nome = nome;
        this.tipo = tipo;
        this.preço = preço;
    }

    public Comida() {
        this.nome = "Maça";
        this.tipo = "Fruta";
        this.preço = 6 "Reais"
    }

    public void saudacao() {
        System.out.println("Olá você quer," + nome + "!" + "Ela é uma" + tipo + "de" + preço + "6 Reais.");
    }

    public String getnome() {
        return nome;
    }

    
    public String gettipo() {
        return tipo;
    }
    public int getpreço() {
        return preço;
    }

    
    public void setnome(String nome) {
        this.nome = nome;
    }

   
    public void settipo(String tipo) {
        this.tipo = tipo;
    }
      public void setpreço(int preço) {
        this.preço = preço;
    }

    @Override
    public String toString() {
        return "Comida [nome=" + nome + ", tipo=" + tipo + " preço=" + preço + "]";
    }
}