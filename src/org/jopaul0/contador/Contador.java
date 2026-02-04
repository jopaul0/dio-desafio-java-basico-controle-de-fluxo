package org.jopaul0.contador;

public class Contador {
    static void contar(int parametroUm, int parametroDois) throws ParametrosInvalidosException {
        if (parametroDois < parametroUm) {
            throw new ParametrosInvalidosException();
        }
        
        int contagem = parametroDois - parametroUm;
        for (int x = 0; x <= contagem; x++) {
            System.out.println(parametroUm + x);
        }
    }
}
