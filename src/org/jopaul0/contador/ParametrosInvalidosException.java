package org.jopaul0.contador;

public class ParametrosInvalidosException extends RuntimeException {
    
    // Contrutor com mensagem personalizada
    public ParametrosInvalidosException(String message) {
        super(message);
    }

    // Construtor padrão com mensagem fixa
    public ParametrosInvalidosException() {
        super("O segundo parâmetro deve ser maior que o primeiro");
    }

    
}
