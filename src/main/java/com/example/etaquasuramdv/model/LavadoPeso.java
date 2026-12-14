package com.example.etaquasuramdv.model;

import java.time.LocalDate;

public class LavadoPeso extends Orden{
    private double peso;

    //Constructor vacío
    public LavadoPeso() {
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
    public double getValorBase() {
        return peso * 3500;
    }

    //Setters
    public void setPeso(double peso) {
        if (peso >= 1) {
            this.peso = peso;
        } else {
            throw new IllegalArgumentException("Ingrese un peso mayor o igual a 1 kg");
        }
    }

    // Métodos
    @Override
    public double calculoDescuento() {
        if(getValorBase() >= 30000) {
            return (getValorBase() * 0.1);
        }
        else {
            return 0;
        }
    }
    @Override
    public double calculoRecargo() {
        if(getModalidad() == EModalidad.EXPRESS) {
            return ((getValorBase() - calculoDescuento()) * 0.2);
        }
        else {
            return 0;
        }
    }
    @Override
    public double calculoFinal() {
        return getValorBase() - calculoDescuento() + calculoRecargo();
    }
}
