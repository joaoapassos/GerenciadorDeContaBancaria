package services;

/**
 *
 * @author joaoapassos
 */

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import dao.ContasDAO;
import exception.ContaInexistenteException;
import exception.SaldoInsuficienteException;
import model.ContaCorrente;
import strategy.TarifaStrategy;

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

    // public List<ContaCorrente> carregarContas(String caminho){
    //     this.contasCaminho = caminho;
    //     try (Stream<String> linhas = Files.lines(Paths.get(caminho))){
    //         return linhas
    //             .map(linha -> linha.split(","))
    //             .filter(p -> p.length == 5)
    //             .map(p -> new ContaCorrente(
    //                 Integer.parseInt(p[0].trim()),
    //                 p[1].trim(),
    //                 p[2].trim(),
    //                 p[3].trim(),
    //                 Double.parseDouble(p[4].trim())
    //             ))
    //             .collect(Collectors.toList());
    //     }
    //     catch(IOException e){
    //         System.err.println("\n\nErro ao ler o arquivo\n\nDetalhes do erro " + e.getMessage());
    //         return Collections.emptyList();
    //     }
    // }

    public List<ContaCorrente> carregarContas(){
        ContasDAO contas = new ContasDAO();
        return contas.listar();
    }

    
    public ContaCorrente loginConta(List<ContaCorrente> contas, String email, String senha) throws ContaInexistenteException{
        for(ContaCorrente conta : contas){
            if(conta.getEmail().equals(email.trim()) && conta.getSenha().equals(senha.trim())) return conta;
        }

        throw new ContaInexistenteException("Email ou senha inválido");
    }

    // public void cadastrarConta(int numero, String titular, String email, String senha){
    //     ContaCorrente conta = new ContaCorrente(numero, titular, email, senha);
    //     try{
    //         atualizarConta(conta);
    //     }
    //     catch(IOException e){
    //         System.err.println("Erro ao salvar conta, detalhes do erro: " + e.getMessage());
    //     }
    // }
    public void cadastrarConta(int numero, String titular, String email, String senha){
        ContaCorrente conta = new ContaCorrente(numero, titular, email, senha);

        ContasDAO dao = new ContasDAO();

        dao.inserir(conta);
    }

    public void cadastrarConta(int numero, String titular, String email, String senha, double saldo){
        ContaCorrente conta = new ContaCorrente(numero, titular, email, senha, saldo);

        ContasDAO dao = new ContasDAO();

        dao.inserir(conta);
    }

    public void sacarValor(ContaCorrente conta, double valor, TarifaStrategy tarifa) throws SaldoInsuficienteException {
        conta.sacar(tarifa.aplicar(valor));

        atualizarConta(conta);
    }

    public void depositarValor(ContaCorrente conta, double valor){
        conta.depositar(valor);

        atualizarConta(conta);
    }

    // public void atualizarConta(ContaCorrente conta) throws IOException {    
    //     List<ContaCorrente> contas = this.carregarContas(this.contasCaminho);
    //     for (int i = 0; i < contas.size(); i++) {
    //     ContaCorrente atual = contas.get(i);
    //     if (atual.getEmail().equals(conta.getEmail()) && atual.getSenha().equals(conta.getSenha())) {
    //         contas.set(i, conta);
    //         break;
    //     }
    // }
    //     StringBuilder dados = new StringBuilder();
    //     for (ContaCorrente c : contas) {
    //         dados.append(c.toString()).append("\n");
    //     }
    //     Files.write(Paths.get(contasCaminho), dados.toString().getBytes());
    // }

    public void atualizarConta(ContaCorrente conta){    
        ContasDAO dao = new ContasDAO();

        dao.atualizar(conta);
    }

    // public void atualizarConta(ContaCorrente conta, String caminho) throws IOException {
    //     String dados = conta.getNumero() + "," + conta.getTitular() + "," + conta.getSaldo();
    //     Files.write(Paths.get(caminho), dados.getBytes());
    // }

    public void deletarConta(ContaCorrente conta){
        ContasDAO dao = new ContasDAO();

        dao.remover(conta.getNumero());
    }

    public List<ContaCorrente> filterBySaldo(List<ContaCorrente> contas, double valor){
        return contas.stream()
            .filter(c -> c.getSaldo() >= valor)
            .collect(Collectors.toList());
    }

    public double calcularSaldoTotal(List<ContaCorrente> contas){
        return contas.stream().mapToDouble(n -> n.getSaldo()).sum();   
    }

    public void imprimirSomaSaldoTotal(List<ContaCorrente> contas){
        System.out.println("Saldo total das contas: R$" + this.calcularSaldoTotal(contas));
    }

    protected String agruparContasPorSaldo(List<ContaCorrente> contas) {
        Map<String, List<ContaCorrente>> agrupados = contas.stream()
            .collect(Collectors.groupingBy(conta -> {
                double saldo = conta.getSaldo();
                if (saldo <= 5000) return "Até R$ 5.000";
                else if (saldo <= 10000) return "De R$ 5.001 a R$ 10.000";
                else return "Acima de R$ 10.000";
            }));

        StringBuilder string = new StringBuilder();

        agrupados.forEach((faixa, lista) -> {
            string.append(faixa).append(":\n");
            lista.forEach(conta -> string.append(" - Conta: ").append(conta.getNumero())
                                        .append(", Titular: ").append(conta.getTitular())
                                        .append(", Email: ").append(conta.getEmail())
                                        .append(", Saldo: R$ ").append(conta.getSaldo()).append("\n"));
        });

        return string.toString();
    }

    public void imprimirContasAgrupadasPorSaldo(List<ContaCorrente> contas){
        System.out.println(agruparContasPorSaldo(contas));
    }

    protected String agruparContasPorSaldoPersonalizado(List<ContaCorrente> contas, Double min, Double max) {
        List<ContaCorrente> filtradas = contas.stream()
            .filter(conta -> {
                double saldo = conta.getSaldo();
                return saldo >= min && saldo <= max;
            })
            .collect(Collectors.toList());

        if (filtradas.isEmpty()) {
            return String.format("\nNenhuma conta encontrada na faixa de R$%.2f a R$%.2f.\n", min, max);
        }

        StringBuilder string = new StringBuilder();
        string.append(String.format("\nContas na faixa de R$%.2f a R$%.2f:\n", min, max));

        filtradas.forEach(conta -> string.append(" - Conta: ").append(conta.getNumero())
                                        .append(", Titular: ").append(conta.getTitular())
                                        .append(", Email: ").append(conta.getEmail())
                                        .append(", Saldo: R$ ").append(String.format("%.2f", conta.getSaldo()))
                                        .append("\n"));

        return string.toString();
}

    public void imprimirContasAgrupadasPorSaldoPersonalizado(List<ContaCorrente> contas, Double min, Double max){
        System.out.println(agruparContasPorSaldoPersonalizado(contas, min, max));
    }

    public void imprimirContas(List<ContaCorrente> contas){
        for(ContaCorrente c : contas){
            System.out.println(c.toString());
        }
    }
}
