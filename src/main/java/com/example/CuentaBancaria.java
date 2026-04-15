package com.example;

public class CuentaBancaria {

    // Atributos privados (encapsulación)
    private String titular;
    private double saldo;

    // Constructor
    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;

        // Validación: no permitir saldo negativo
        if (saldoInicial < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldoInicial;
        }
    }

    // Getter de titular
    public String getTitular() {
        return titular;
    }

    // Setter de titular
    public void setTitular(String titular) {
        this.titular = titular;
    }

    // Getter de saldo (SIN setter)
    public double getSaldo() {
        return saldo;
    }

    // Método depositar
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("Error: la cantidad a depositar debe ser mayor que 0.");
        }
    }

    // Método retirar
    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: la cantidad a retirar debe ser mayor que 0.");
        } else if (cantidad > saldo) {
            System.out.println("Error: saldo insuficiente.");
        } else {
            saldo -= cantidad;
            System.out.println("Retiro exitoso. Nuevo saldo: " + saldo);
        }
    }
}