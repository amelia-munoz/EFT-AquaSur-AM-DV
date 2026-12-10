package com.example.etaquasuramdv.model;

import java.time.LocalDate;

public class LavadoSeco extends Orden{

    private ECategoria categoria;
    private int cantidadCategoria;
    private double valorBase;

    //Constructor vacío
    public LavadoSeco() {
    }
    //Constructor sobrecargado
    public LavadoSeco(String codigo, LocalDate fechaIngreso, EModalidad modalidad, ECategoria categoria, int cantidadCategoria) {
        super(codigo, fechaIngreso, modalidad);
        setServicio(ETipoServicio.LAVADO_SECO);
        setCategoria(categoria);
        setCantidadCategoria(cantidadCategoria);
        setValorBase(valorBase);
    }

    //Getters
    public ECategoria getCategoria() {
        return categoria;
    }
    public int getCantidadCategoria() {
        return cantidadCategoria;
    }
    public double getValorBase() {
        return valorBase;
    }

    //Setters
    public void setCategoria(ECategoria categoria) {
        this.categoria = categoria;
    }
    public void setValorBase(double valorBase) {
        this.valorBase = this.categoria.getValor() * getCantidadCategoria();
    }
    public void setCantidadCategoria(int cantidadCategoria) {
        this.cantidadCategoria = cantidadCategoria;
    }

    // Métodos
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("LavadoSeco{");
        sb.append(super.toString());
        sb.append("categoria=").append(categoria);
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
