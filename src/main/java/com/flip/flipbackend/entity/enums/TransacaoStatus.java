package com.flip.flipbackend.entity.enums;

public enum TransacaoStatus {
    EFETIVADA("EFETIVADA"),
    PENDENTE("PENDENTE"),
    PLANEJADA("PLANEJADA");

    private final String tipo;

    TransacaoStatus(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }
}
