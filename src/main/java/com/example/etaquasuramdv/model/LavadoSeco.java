package com.example.etaquasuramdv.model;

import java.time.LocalDate;

public class LavadoSeco extends Orden{

    private ECategoria categoria;
    private int cantidadCategoria;

    //Constructor vacío
    public LavadoSeco() {
        setServicio(ETipoServicio.LAVADO_SECO);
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
    @Override
    public double getValorBase() {
        return categoria.getValor() * cantidadCategoria;
    }

    //Setters
    public void setCategoria(ECategoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("Debe seleccionar una categoría");
        }
        this.categoria = categoria;
    }
    public void setCantidadCategoria(int cantidadCategoria) {
        if (cantidadCategoria > 0) {
            this.cantidadCategoria = cantidadCategoria;
        } else {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
    }
}
