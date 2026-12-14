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

    public String getRut() {
        return rut;
    }



    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {

        /*Validar que el nombre tenga obligatoriamente un carácter de a-z
        sin distinguir mayúscula. [+] sintaxis que pide 1 o m+as veces lo anterior
        Sin eso, ya que el métodoo matches revisa el texto completo,
        rechazaría cualquier métodoo de más de una letra
         */
        if (!nombres.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException("Ingrese un nombre válido");

        }

        //substring devuelve una parte del texto según el índice (empieza en 0)
        // se usa substring (inicio,fin) o substring (inicio) : toma de inicio a final de la cadena
        this.nombres = nombres.substring (0,1).toUpperCase() + nombres.substring(1).toLowerCase();
    }


    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        apellidos = apellidos.trim();

            if (!apellidos.matches("[a-zA-Z]+")) {
                throw new IllegalArgumentException("El apellido solo debe contener letras");
            }

            this.apellidos = apellidos.substring(0, 1).toUpperCase() + apellidos.substring(1).toLowerCase();
    }


    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

}
