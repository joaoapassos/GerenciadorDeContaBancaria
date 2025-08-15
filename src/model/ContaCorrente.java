package model;

/**
 *
 * @author joaoapassos
 */

import exception.SaldoInsuficienteException;

public class ContaCorrente extends Conta{

    public ContaCorrente(int numero, String titular, String email, String senha){
        super(numero, titular, email, senha, 0);
    }
    public ContaCorrente(int numero, String titular, String email, String senha, double saldo){
        super(numero, titular, email, senha, saldo);
    }

    @Override
    public void sacar(double valor) throws SaldoInsuficienteException{
        if(saldo < valor) throw new SaldoInsuficienteException("Saldo insuficiente, não é possivel sacar!");
        else saldo -= valor;
    }

    public void imprimirDados(){
        System.out.println(toString());
    }
    
    @Override
    public String toString() {
        return super.toString();
    }
}
