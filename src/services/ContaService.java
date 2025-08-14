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

import exception.SaldoInsuficienteException;
import model.ContaCorrente;

public class ContaService {
    // public ContaCorrente lerConta(String caminho) throws IOException{
    //     List<String> linhas = Files.readAllLines(Paths.get(caminho));
    //     String[] dados = linhas.get(0).split(",");
    //     int numero = Integer.parseInt(dados[0].trim());
    //     String titular = dados[1].trim();
    //     double saldo = Double.parseDouble(dados[2].trim());
    //     return new ContaCorrente(numero, titular, saldo, "");
    // }

    public List<ContaCorrente> carregarContas(String caminho){
        try (Stream<String> linhas = Files.lines(Paths.get(caminho))){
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

    public ContaCorrente loginConta(List<ContaCorrente> Contas, String email, String senha){
        
        
    }

    public void sacarValor(ContaCorrente conta, double valor) throws SaldoInsuficienteException {
        conta.sacar(valor);
    }

    public void atualizarConta(ContaCorrente conta, String caminho) throws IOException {
        String dados = conta.getNumero() + "," + conta.getTitular() + "," + conta.getSaldo();
        Files.write(Paths.get(caminho), dados.getBytes());
    }

}
