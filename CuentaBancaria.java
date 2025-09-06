package org.example;

public class CuentaBancaria{
    private double saldo;
    public CuentaBancaria() {
        this.saldo = 0.0;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("el monto a depositar debe ser positivo");
        }
        saldo += monto;
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a retirar debe ser positivo.");
        }
        if (monto > saldo) {
            throw new IllegalArgumentException("Fondos insuficientes. Saldo disponible: " + saldo);
        }
        saldo -= monto;
    }



    public double getSaldo() {
        return saldo;
    }
}

