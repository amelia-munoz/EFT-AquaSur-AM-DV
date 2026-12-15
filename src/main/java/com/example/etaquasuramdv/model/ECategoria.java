package com.example.etaquasuramdv.model;

public enum ECategoria {
    CAMISA("Camisa - $2500", 2500),
    PANTALON("Pantalón - $3000", 3000),
    CHAQUETA("Chaqueta - $5000", 5000),
    ABRIGO("Abrigo - $7000", 7000);

    private final String descripcion;
    private final int valor;

    ECategoria(String descripcion, int valor) {
        this.descripcion = descripcion;
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
