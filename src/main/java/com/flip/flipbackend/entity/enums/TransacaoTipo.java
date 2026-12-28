package com.flip.flipbackend.entity.enums;

public enum TransacaoTipo {
    RECEITA("RECEITA"),
    DESPESA("DESPESA"),
    TRANSFERENCIA("TRANSFERENCIA");

    private final String tipo;

    TransacaoTipo(String tipo){
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }
}
