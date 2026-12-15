package com.example.etaquasuramdv.model;

import java.time.LocalDate;

public class LavadoPeso extends Orden{
    private double peso;

    //Constante
    private static final double PRECIO_KG = 3500;

    //Constructor vacío
    public LavadoPeso() {
        setServicio(ETipoServicio.LAVADO_PESO);
    }

    //Constructor sobrecargado
    public LavadoPeso(String codigo, LocalDate fechaIngreso, EModalidad modalidad, double peso, Cliente cliente) {
        super(codigo, fechaIngreso, modalidad, cliente);
        setServicio(ETipoServicio.LAVADO_PESO);
        setPeso(peso);
    }

    //Getters
    public double getPeso() {
        return peso;
    }
    @Override
    public double getValorBase() { return peso * PRECIO_KG; }

    //Setters
    public void setPeso(double peso) {
        if (peso >= 1) {
            this.peso = peso;
        } else {
            throw new IllegalArgumentException("Ingrese un peso mayor o igual a 1 kg");
        }
    }
}
