package com.example.etaquasuramdv.model;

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
        if (nombres == null || nombres.isBlank()) {
            throw new IllegalArgumentException("Debe ingresar nombre(s)");
        }
        this.nombres = nombres.trim();
    }
    public void setApellidos(String apellidos) {
        if (apellidos == null || apellidos.isBlank()) {
            throw new IllegalArgumentException("Debe ingresar apellidos");
        }
        this.apellidos = apellidos.trim();
    }
    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.trim().matches("\\+56[0-9]{9}")) {
            throw new IllegalArgumentException("Debe ingresar un teléfono en formato [+56912345678]");
        }
        this.telefono = telefono.trim();
    }
    public void setCorreo(String correo) {
        if (correo == null || !correo.trim().matches("\\S+@\\S+\\.\\S+")) {
            throw new IllegalArgumentException("Debe ingresar un correo válido");
        }
        this.correo = correo.trim().toLowerCase();
    }

    //Métodos
    @Override
    public String toString() {
        return this.nombres + " " + this.apellidos ;
    }
}
