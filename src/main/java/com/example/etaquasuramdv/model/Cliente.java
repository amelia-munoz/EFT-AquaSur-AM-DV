package com.example.etaquasuramdv.model;


import com.example.etaquasuramdv.dao.ClienteDAO;
import com.example.etaquasuramdv.dao.OrdenDAO;

import java.sql.SQLException;
import java.util.List;

public class Cliente {
    private final String rut;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String correo;

    public Cliente(String rut, String nombres, String apellidos, String telefono, String correo) {

        //Dejé el validador aqui porque rut es final, ya que debe ser inmutable
        //matches: comprueba si algo coincide por completo segun un patron dado. retorna boolean
        //[]: UN SOLO carácter de los que están dentro (no se usan comas para separar, porque la coma tambien es un caracter)
        //{}: Cuantificador; Indica cuantas veces debe aparecer el elemento que esta antes
        if (rut == null) {
          throw new IllegalArgumentException("RUT inválido, use formato [10558678-K]");
        }

        rut = rut.trim().toUpperCase();
        if (!rut.matches("[0-9]{7,8}-[0-9K]")) {
            throw new IllegalArgumentException("RUT inválido, use formato [10558678-K]");
        }
        this.rut = rut;
        this.setNombres(nombres);
        this.setApellidos(apellidos);
        this.setTelefono(telefono);
        this.setCorreo(correo);
    }

    //Getters
    public String getRut() {
        return rut;
    }
    public String getNombres() {
        return nombres;
    }
    public String getApellidos() {
        return apellidos;
    }
    public String getTelefono() {
        return telefono;
    }
    public String getCorreo() {
        return correo;
    }

    //Setters
    public void setNombres(String nombres) {
        if (!nombres.isBlank()) {
            this.nombres = nombres;
        } else {
            throw new IllegalArgumentException("Debe ingresar nombre(s)");
        }
    }
    public void setApellidos(String apellidos) {
        if (!apellidos.isBlank()) {
            this.apellidos = apellidos;
        } else {
            throw new IllegalArgumentException("Debe ingresar apellidos");
        }
    }
    public void setTelefono(String telefono) {
        if (!telefono.isBlank() && telefono.contains("+") && telefono.length() == 12) {
            this.telefono = telefono;
        } else {
            throw new IllegalArgumentException("Debe ingresar un teléfono en formato [+56912345678]");
        }
    }
    public void setCorreo(String correo) {
        if (!correo.isBlank() && correo.contains("@") && (correo.contains(".com") || correo.contains(".cl"))) {
            this.correo = correo;
        } else {
            throw new IllegalArgumentException("Debe ingresar un correo válido");
        }
    }

    //Métodos
    @Override
    public String toString() {
        return this.nombres + " " + this.apellidos ;
    }
    public void crear() throws SQLException {
        ClienteDAO dao = new ClienteDAO();
    }
    public List<Cliente> leer() throws SQLException {
        ClienteDAO dao = new ClienteDAO();
        return dao.read();
    }
    public void actualizar() throws SQLException {
        ClienteDAO dao = new ClienteDAO();
        dao.update(this);
    }
    public void eliminar() throws SQLException {
        ClienteDAO dao = new ClienteDAO();
        dao.delete(this);
    }
}
