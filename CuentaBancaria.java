package org.example;

public class CuentaBancaria{
    private double saldo;
    public CuentaBancaria() {
        this.saldo = 0.0;
    }

    public void depositar(double monto) {
        if (monto <= 1000) {
            throw new IllegalArgumentException("El monto debe ser mayor a $ 1000");
        }
        saldo += monto;
    }

    public void retirar(double monto) {
        if (monto <= 1000) {
            throw new IllegalArgumentException("El monto minimo a retirar es $ 1000.");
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

