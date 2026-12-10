package com.example.etaquasuramdv.model;

import java.time.LocalDate;

public class LavadoPeso extends Orden{
    private double peso;
    private double valorBase;

    //Constructor vacío
    public LavadoPeso() {
    }

    //Constructor sobrecargado
    public LavadoPeso(String codigo, LocalDate fechaIngreso, EModalidad modalidad, double peso) {
        super(codigo, fechaIngreso, modalidad);
        setServicio(ETipoServicio.LAVADO_PESO);
        setPeso(peso);
        setValorBase(valorBase);
    }

    //Getters
    public double getPeso() {
        return peso;
    }
    public double getValorBase() {
        return valorBase;
    }

    //Setters
    public void setPeso(double peso) {
        if (peso >= 1) {
            this.peso = peso;
        } else {
            throw new IllegalArgumentException("Ingrese un peso mayor o igual a 1 kg.");
        }
    }

    public void setValorBase(double valorBase) {
        this.valorBase = getPeso() * 3500;
    }

    // Métodos
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("LavadoPeso{");
        sb.append(super.toString());
        sb.append("peso=").append(peso);
        sb.append(", valorBase=").append(valorBase);
        sb.append(", valorTotal=").append(calculoFinal());
        sb.append('}');
        return sb.toString();
    }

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
