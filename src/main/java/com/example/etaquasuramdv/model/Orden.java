package com.example.etaquasuramdv.model;

import java.time.LocalDate;

public abstract class Orden implements ICalculable{
    private String codigo;
    private LocalDate fechaIngreso;
    private ETipoServicio servicio;
    private EModalidad modalidad;
    private EEstado estado;

    //Constructor vacío
    public Orden() {
    }

    //Constructor sobrecargado
    public Orden(String codigo, LocalDate fechaIngreso, EModalidad modalidad) {
        setCodigo(codigo);
        setFechaIngreso(fechaIngreso);
        setModalidad(modalidad);
        this.estado = EEstado.PENDIENTE;
    }

    //Getters
    public String getCodigo() {
        return codigo;
    }
    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }
    public ETipoServicio getServicio() {
        return servicio;
    }
    public EModalidad getModalidad() {
        return modalidad;
    }
    public EEstado getEstado() {
        return estado;
    }
    public double getValorFinal() { return calculoFinal(); }
    public abstract double getValorBase();

    //Setters
    public void setCodigo(String codigo) {
        if (codigo != null && !codigo.isEmpty()) {
            this.codigo = codigo;
        }
        else {
            throw new IllegalArgumentException("Ingrese un código.");
        }
    }
    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
    public void setServicio(ETipoServicio servicio) {
        this.servicio = servicio;
    }
    public void setModalidad(EModalidad modalidad) {
        this.modalidad = modalidad;
    }
    public void setEstado(EEstado estado) {
        this.estado = estado;
    }

    //Metodos
    public void cambiarEstado() {
        if (getEstado() == EEstado.PENDIENTE) {
            setEstado(EEstado.ENTREGADA);
        }
    }
}
