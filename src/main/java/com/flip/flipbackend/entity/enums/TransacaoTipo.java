package com.flip.flipbackend.entity.enums;

public enum TransacaoTipo {
    RECEITA("RECEITA"),
    DESPESA("DESPESA"),
    TRANSFERENCIA_ENTRADA("TRANSFERENCIA_ENTRADA"),
    TRANSFERENCIA_SAIDA("TRANSFERENCIA_SAIDA");

    private final String tipo;

    TransacaoTipo(String tipo){
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }
}
