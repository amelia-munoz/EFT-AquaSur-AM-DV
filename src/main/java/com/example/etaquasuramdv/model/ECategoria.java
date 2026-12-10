package com.example.etaquasuramdv.model;

public enum ECategoria {
    CAMISA(2500), PANTALON(3000), CHAQUETA(5000), ABRIGO(7000);

    private final int valor;

    ECategoria(int valor) {
        this.valor = valor;
    }
    public int getValor() {
        return valor;
    }
}
