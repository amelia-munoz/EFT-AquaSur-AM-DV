package com.example.etaquasuramdv.model;

public enum ETipoServicio {
    LAVADO_PESO ("Lavado por peso"),
    LAVADO_SECO ("Lavado en seco");

    private final String descripcion;

    ETipoServicio(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
