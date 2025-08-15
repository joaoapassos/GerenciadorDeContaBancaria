package services;

/**
 *
 * @author joaoapassos
 */

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import exception.ContaInexistenteException;
import exception.SaldoInsuficienteException;
import model.ContaCorrente;

public class ContaService {

    private String contasCaminho;

    // public ContaCorrente lerConta(String caminho) throws IOException{
    //     List<String> linhas = Files.readAllLines(Paths.get(caminho));
    //     String[] dados = linhas.get(0).split(",");
    //     int numero = Integer.parseInt(dados[0].trim());
    //     String titular = dados[1].trim();
    //     double saldo = Double.parseDouble(dados[2].trim());
    //     return new ContaCorrente(numero, titular, saldo, "");
    // }

    public List<ContaCorrente> carregarContas(String caminho){
        this.contasCaminho = caminho;

        try (Stream<String> linhas = Files.lines(Paths.get(contasCaminho))){
            return linhas
                .map(linha -> linha.split(","))
                .filter(p -> p.length == 5)
                .map(p -> new ContaCorrente(
                    Integer.parseInt(p[0].trim()),
                    p[1].trim(),
                    p[2].trim(),
                    p[3].trim(),
                    Double.parseDouble(p[4].trim())
                ))
                .collect(Collectors.toList());
        }
        catch(IOException e){
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public ContaCorrente loginConta(List<ContaCorrente> contas, String email, String senha) throws ContaInexistenteException{
        for(ContaCorrente conta : contas){
            if(conta.getEmail() == email && conta.getSenha() == senha) return conta;
        }

        throw new ContaInexistenteException("Email ou senha inválido");
    }

    public void cadastrarConta(int numero, String titular, String email, String senha){
        ContaCorrente conta = new ContaCorrente(numero, titular, email, senha);

        try{
            atualizarConta(conta);
        }
        catch(IOException e){
            System.err.println("Erro ao salvar conta, detalhes do erro: " + e.getMessage());
        }
    }

    public void cadastrarConta(int numero, String titular, String email, String senha, double saldo){
        ContaCorrente conta = new ContaCorrente(numero, titular, email, senha, saldo);

        try{
            atualizarConta(conta);
        }
        catch(IOException e){
            System.err.println("Erro ao salvar conta, detalhes do erro: " + e.getMessage());
        }
    }

    public void sacarValor(ContaCorrente conta, double valor) throws SaldoInsuficienteException {
        conta.sacar(valor);

        try{
            atualizarConta(conta);
        }
        catch(IOException e){
            System.err.println("Erro ao atualizar arquivo, detalhes do erro: " + e.getMessage());
        }
    }

    public void depositarValor(ContaCorrente conta, double valor){
        conta.depositar(valor);

        try{
            atualizarConta(conta);
        }
        catch(IOException e){
            System.err.println("Erro ao atualizar arquivo, detalhes do erro: " + e.getMessage());
        }
    }

    public void atualizarConta(ContaCorrente conta) throws IOException {
        String dados = conta.getNumero() + "," + conta.getTitular() + "," + conta.getSaldo();
        Files.write(Paths.get(contasCaminho), dados.getBytes());
    }

    public void atualizarConta(ContaCorrente conta, String caminho) throws IOException {
        String dados = conta.getNumero() + "," + conta.getTitular() + "," + conta.getSaldo();
        Files.write(Paths.get(caminho), dados.getBytes());
    }

}
