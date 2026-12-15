package com.example.etaquasuramdv.model;

import java.time.LocalDate;

public abstract class Orden implements ICalculable {
    private String codigo;
    private LocalDate fechaIngreso;
    private ETipoServicio servicio;
    private EModalidad modalidad;
    private EEstado estado = EEstado.PENDIENTE;
    private Cliente cliente;

    //Constantes
    private static final double MIN_DESCUENTO = 30000;
    private static final double DESCUENTO = 0.10;
    private static final double RECARGO_EXPRESS = 0.20;

    //Constructor vacío
    public Orden() {
    }

    //Constructor sobrecargado
    public Orden(String codigo, LocalDate fechaIngreso, EModalidad modalidad, Cliente cliente) {
        setCodigo(codigo);
        setFechaIngreso(fechaIngreso);
        setModalidad(modalidad);
        setCliente(cliente);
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
    public Cliente getCliente() {
        return cliente;
    }
    public double getValorFinal() {
        return calculoFinal();
    }
    public abstract double getValorBase();

    //Setters
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Ingrese un código");
        }
        this.codigo = codigo;
    }
    public void setFechaIngreso(LocalDate fechaIngreso) {
        if (fechaIngreso == null) {
            throw new IllegalArgumentException("Ingrese una fecha de ingreso");
        }
        this.fechaIngreso = fechaIngreso;
    }
    public void setServicio(ETipoServicio servicio) {
        this.servicio = servicio;
    }
    public void setModalidad(EModalidad modalidad) {
        if (modalidad == null) {
            throw new IllegalArgumentException("Debe seleccionar una modalidad");
        }
        this.modalidad = modalidad;
    }
    public void setEstado(EEstado estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo");
        }
        this.estado = estado;
    }
    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Debe seleccionar un cliente");
        }
        this.cliente = cliente;
    }

    //Metodos
    public boolean puedeEliminarse() {
        return estado == EEstado.PENDIENTE;
    }
    public boolean puedeEntregarse() {
        return estado == EEstado.PENDIENTE;
    }
    public boolean puedeModificarse() {
        return estado == EEstado.PENDIENTE;
    }
    public void cambiarEstado() {
        if (!puedeEntregarse()) {
            throw new IllegalArgumentException("La orden ya fue entregada");
        }
        setEstado(EEstado.ENTREGADA);
    }
    @Override
    public double calculoDescuento() {
        return getValorBase() >= MIN_DESCUENTO ? getValorBase() * DESCUENTO : 0;
    }
    @Override
    public double calculoRecargo() {
        return getModalidad() == EModalidad.EXPRESS
                ? (getValorBase() - calculoDescuento()) * RECARGO_EXPRESS : 0;
    }
    @Override
    public double calculoFinal() {
        return getValorBase() - calculoDescuento() + calculoRecargo();
    }
}
