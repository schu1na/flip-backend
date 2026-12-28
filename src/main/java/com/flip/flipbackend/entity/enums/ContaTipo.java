package com.flip.flipbackend.entity.enums;

public enum ContaTipo {
    CONTA_CORRENTE("CONTA_CORRENTE"),
    DINHEIRO_FISICO("DINHEIRO_FISICO"),
    CARTAO_CREDITO("CARTAO_CREDITO");

    private final String tipo;

    ContaTipo(String tipo){
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }
}
