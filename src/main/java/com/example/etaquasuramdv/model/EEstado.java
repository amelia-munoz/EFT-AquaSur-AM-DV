package com.example.etaquasuramdv.model;

public enum EEstado {
    PENDIENTE("Pendiente"),
    ENTREGADO("Entregado");

    private final String descripcion;

    EEstado(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
