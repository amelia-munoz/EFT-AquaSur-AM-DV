package com.example.etaquasuramdv.model;

import java.time.LocalDate;

public class Pruebas {
    public static void main(String[] args) {

        LavadoPeso lp = new LavadoPeso("A-01", LocalDate.now(),EModalidad.EXPRESS,10);
        LavadoSeco ls = new LavadoSeco("A-02", LocalDate.now(), EModalidad.EXPRESS, ECategoria.ABRIGO, 5);

        System.out.println(ls.toString());
    }
}
