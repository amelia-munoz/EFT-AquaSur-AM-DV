package com.example.etaquasuramdv.model;

public enum EModalidad {
    NORMAL("Normal"),
    EXPRESS("Express");

    private final String descripcion;

    EModalidad(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
