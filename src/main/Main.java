package main;

import models.Persona;

import java.time.LocalDate;
import java.time.Period;

public class Main {
    public static void main(String[] args) {

        LocalDate hoy = LocalDate.now();

        Persona mauro = new Persona("delgado", "mauro", LocalDate.of(2007, 11, 29), true);

        System.out.println(mauro);

        int edad = Period.between(mauro.getFechaNacimiento(), hoy).getYears();

        System.out.println(mauro.getNombres() + " tiene " + edad + " años.");

    }
}
