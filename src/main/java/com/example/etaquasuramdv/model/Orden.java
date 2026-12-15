package com.example.etaquasuramdv.model;

import com.example.etaquasuramdv.dao.OrdenDAO;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public abstract class Orden implements ICalculable{
    private String codigo;
    private LocalDate fechaIngreso;
    private ETipoServicio servicio;
    private EModalidad modalidad;
    private EEstado estado;
    private Cliente cliente;

    //Constructor vacío
    public Orden() {
    }

    //Constructor sobrecargado
    public Orden(String codigo, LocalDate fechaIngreso, EModalidad modalidad, Cliente cliente) {
        setCodigo(codigo);
        setFechaIngreso(fechaIngreso);
        setModalidad(modalidad);
        setCliente(cliente);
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
    public Cliente getCliente() {
        return cliente;
    }
    public double getValorFinal() { return calculoFinal(); }
    public abstract double getValorBase();

    //Setters
    public void setCodigo(String codigo) {
        if (codigo != null && !codigo.isEmpty()) {
            this.codigo = codigo;
        }
        else {
            throw new IllegalArgumentException("Ingrese un código");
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
    public void setCliente(Cliente cliente) {
        if (cliente != null) {
            this.cliente = cliente;
        }
        else {
            throw new IllegalArgumentException("Debe seleccionar un cliente");
        }
    }

    //Metodos
    public void cambiarEstado() {
        if (getEstado() == EEstado.PENDIENTE) {
            setEstado(EEstado.ENTREGADA);
        }
    }
    public void crear() throws SQLException {
        OrdenDAO dao = new OrdenDAO();
    }
    public List<Orden> leer() throws SQLException {
        OrdenDAO dao = new OrdenDAO();
        return dao.read();
    }
    public void actualizar() throws SQLException {
        OrdenDAO dao = new OrdenDAO();
        dao.update(this);
    }
    public void eliminar() throws SQLException {
        OrdenDAO dao = new OrdenDAO();
        dao.delete(this);
    }
}
