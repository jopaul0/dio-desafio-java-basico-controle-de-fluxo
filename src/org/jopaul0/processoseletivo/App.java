package org.jopaul0.processoseletivo;

import java.util.concurrent.ThreadLocalRandom;

public class App {
    // Constantes
    static int NUMERO_VEZES_LIGACAO = 3;
    static int NUMERO_SELECIONADOS = 5;

    public static void main(String[] args) {
        // Dados iniciais
        Candidato[] candidatos = gerarCandidatos();
        Candidato[] candidatosSelecionados = new Candidato[NUMERO_SELECIONADOS];
        int selecionados = 0;
        double salarioBase = gerarSalarioPretendido();

        // Gerando salario base da vaga
        System.out.printf("Salário Base da Vaga: R$ %.2f%n", salarioBase);
        System.out.println("-------------------------------");

        // Processo seletivo
        for (Candidato candidato : candidatos) {
            if (selecionados == NUMERO_SELECIONADOS) {
                break;
            }

            System.out.printf("Candidato: %s - Salário Pretendido: R$ %.2f%n", candidato.getNome(),
                    candidato.getSalarioPretendido());

            if (candidato.getSalarioPretendido() <= salarioBase) {
                for (int tentativa = 1; tentativa <= NUMERO_VEZES_LIGACAO; tentativa++) {
                    if (candidato.atender()) {
                        candidatosSelecionados[selecionados++] = candidato;
                        System.out.printf("Candidato %s foi selecionado!%n", candidato.getNome());
                        break;
                    } else {
                        System.out.printf("Tentativa %d: Candidato %s não atendeu.%n", tentativa, candidato.getNome());
                    }
                }
            } else {
                System.out.printf("Candidato %s não atende ao requisito salarial.%n", candidato.getNome());
            }
            System.out.println("-------------------------------");
        }

        // Exibindo candidatos selecionados
        try {
            System.out.println("\nCandidatos Selecionados:");
            for (Candidato candidato : candidatosSelecionados) {
                if (candidato != null) {
                    System.out.printf("%s - Salário Pretendido: R$ %.2f%n", candidato.getNome(), candidato.getSalarioPretendido());
                }
            }
        } catch (Exception e) {
            System.out.println("Existem menos de 5 candidatos selecionados.");
        }
    }

    public static Candidato[] gerarCandidatos() {
        Candidato[] candidatos = new Candidato[10];
        candidatos[0] = new Candidato("João", gerarSalarioPretendido());
        candidatos[1] = new Candidato("Maria", gerarSalarioPretendido());
        candidatos[2] = new Candidato("Pedro", gerarSalarioPretendido());
        candidatos[3] = new Candidato("Ana", gerarSalarioPretendido());
        candidatos[4] = new Candidato("Lucas", gerarSalarioPretendido());
        candidatos[5] = new Candidato("Fernanda", gerarSalarioPretendido());
        candidatos[6] = new Candidato("Carlos", gerarSalarioPretendido());
        candidatos[7] = new Candidato("Juliana", gerarSalarioPretendido());
        candidatos[8] = new Candidato("Roberto", gerarSalarioPretendido());
        candidatos[9] = new Candidato("Patrícia", gerarSalarioPretendido());
        return candidatos;
    }

    public static double gerarSalarioPretendido() {
        return ThreadLocalRandom.current().nextDouble(1000.0, 5000.0);
    }

}
