package org.jopaul0.processoseletivo;

import java.util.Random;

public class Candidato {
    private String nome;
    private double salarioPretendido;

    public Candidato(String nome, double salarioPretendido) {
        this.nome = nome;
        this.salarioPretendido = salarioPretendido;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }
    public double getSalarioPretendido() {
        return salarioPretendido;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setSalarioPretendido(double salarioPretendido) {
        this.salarioPretendido = salarioPretendido;
    }

    // Outros métodos relevantes
    public boolean atender(){
        return new Random().nextBoolean();
    }
}
