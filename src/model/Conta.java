package model;

/**
 *
 * @author joaoapassos
 */

import exception.SaldoInsuficienteException;

public abstract class Conta {
    protected int numero;
    protected String titular;
    protected String email;
    protected String senha;
    protected double saldo;

    Conta(int numero, String titular, String email, String senha, double saldo){
        this.numero = numero;
        this.titular = titular;
        this.email = email;
        this.senha = senha;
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

    public String getEmail() {
        return email;
    }
    public String getSenha() {
        return senha;
    }

    public abstract void imprimirDados();

    @Override
    public String toString() {
        return numero + "," + titular + "," + email + "," + senha + "," + saldo;
    }
}
