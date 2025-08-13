package model;

/**
 *
 * @author joaoapassos
 */

import exception.SaldoInsuficienteException;

public abstract class Conta {
    protected int numero;
    protected String titular;
    protected double saldo;

    Conta(int numero, String titular, double saldo){
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    abstract void sacar(double valor) throws SaldoInsuficienteException;

    public void depositar(double valor){
        this.saldo += valor;
    }

    public double getSaldo() {
        return saldo;
    }
    public int getNumero() {
        return numero;
    }
    public String getTitular() {
        return titular;
    }

    public abstract void imprimirDados();

    @Override
    public String toString() {
        return numero + "," + titular + "," + saldo;
    }
}
