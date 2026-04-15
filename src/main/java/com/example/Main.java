package com.example;

import main.java.com.example.CuentaBancaria;
import main.java.com.example.Estudiante;
import main.java.com.example.Libro;

public class Main {
    public static void main(String[] args) {

        // Constructor vacío
        Libro libro1 = new Libro();
        libro1.mostrarDetalles();

        // Constructor con título y autor
        Libro libro2 = new Libro("Cien Años de Soledad", "Gabriel García Márquez");
        libro2.mostrarDetalles();

        // Constructor completo
        Libro libro3 = new Libro("El Principito", "Antoine de Saint-Exupéry", 96);
        libro3.mostrarDetalles();

        CuentaBancaria cuenta = new CuentaBancaria("Juan", 1000);

        cuenta.depositar(500);
        cuenta.retirar(200);
        cuenta.retirar(2000); // error

        System.out.println("Titular: " + cuenta.getTitular());
        System.out.println("Saldo final: " + cuenta.getSaldo());

        Estudiante e1 = new Estudiante("Carlos", 20, 3.5);
        e1.mostrarInfo();

        System.out.println("---------");

        Estudiante e2 = new Estudiante();
        e2.setNombre("Ana");
        e2.setEdad(18);
        e2.setPromedio(2.8);
        e2.mostrarInfo();
    }

}
    
    

      
    


    
