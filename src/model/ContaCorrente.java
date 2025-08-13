package model;

/**
 *
 * @author joaoapassos
 */

import exception.SaldoInsuficienteException;

public class ContaCorrente extends Conta{

    public ContaCorrente(int numero, String titular, double saldo){
        super(numero, titular, saldo);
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
