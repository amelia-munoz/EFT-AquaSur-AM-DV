package com.example.etaquasuramdv.model;

import java.time.LocalDate;

public class LavadoSeco extends Orden{

    private ECategoria categoria;
    private int cantidadCategoria;

    //Constructor vacío
    public LavadoSeco() {
    }
    //Constructor sobrecargado
    public LavadoSeco(String codigo, LocalDate fechaIngreso, EModalidad modalidad, Cliente cliente, ECategoria categoria, int cantidadCategoria) {
        super(codigo, fechaIngreso, modalidad, cliente);
        setServicio(ETipoServicio.LAVADO_SECO);
        setCategoria(categoria);
        setCantidadCategoria(cantidadCategoria);
    }

    //Getters
    public ECategoria getCategoria() {
        return categoria;
    }
    public int getCantidadCategoria() {
        return cantidadCategoria;
    }
    public double getValorBase() {
        return categoria.getValor() * cantidadCategoria;
    }

    //Setters
    public void setCategoria(ECategoria categoria) {
        this.categoria = categoria;
    }
    public void setCantidadCategoria(int cantidadCategoria) {
        if (cantidadCategoria > 0) {
            this.cantidadCategoria = cantidadCategoria;
        } else {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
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
