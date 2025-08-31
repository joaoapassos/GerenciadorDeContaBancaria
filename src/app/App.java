package app;

/**
 *
 * @author joaoapassos
 */

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

import exception.ContaInexistenteException;
import exception.SaldoInsuficienteException;
import model.ContaCorrente;
import services.ContaService;
import strategy.FiltroByNumberPar;
import strategy.FiltroBySaldoMaiorQ;
import strategy.OrdenacaoByName;
import strategy.OrdenacaoDecrecente;
import strategy.TarifaStrategy;

public class App {
    public static void main(String[] args){
        ContaService cs = new ContaService();
        // List<ContaCorrente> contas = cs.carregarContas("./src/resources/contas.txt");
        List<ContaCorrente> contas = cs.carregarContas();

        System.out.println(" \n\nLista de contas -----------------------");

        cs.imprimirContas(contas);

        // FiltroBySaldoMaiorQ filtroBySaldoMaiorQ = new FiltroBySaldoMaiorQ(5000);
        // List<ContaCorrente> filtrados = filtroBySaldoMaiorQ.aplicarFiltro(contas);

        // System.out.println("\nFiltrados pelo valor de R$5000---------------------------------");
        // System.out.println(filtrados.toString());

        
        // FiltroByNumberPar filtroByNumberPar = new FiltroByNumberPar();

        // filtrados = filtroByNumberPar.aplicarFiltro(contas);

        // System.out.println("\nFiltrados pelo numero de par---------------------------------");
        // System.out.println(filtrados.toString());

        // OrdenacaoDecrecente ordenacaoDecrecente = new OrdenacaoDecrecente();
        // List<ContaCorrente> ordenados = ordenacaoDecrecente.aplicarOrdenacao(contas);

        // System.out.println("\nOrdenados de forma decrecente------------------------------");
        // System.out.println(ordenados.toString());

        // OrdenacaoByName ordenacaoByName = new OrdenacaoByName();
        // ordenados = ordenacaoByName.aplicarOrdenacao(contas);

        // System.out.println("\nOrdenados pelo nome------------------------------");
        // System.out.println(ordenados.toString());


        // try{
        //     ContaCorrente joao = cs.loginConta(contas, "ana@email.com", "456");


        //     cs.sacarValor(joao, 1000, TarifaStrategy.FIXA);
        //     System.out.println(joao.getSaldo());
        //     cs.depositarValor(joao, 1010);
        //     cs.sacarValor(joao, 1000, TarifaStrategy.PERCENTUAL);
        //     System.out.println(joao.getSaldo());
        //     cs.depositarValor(joao, 1010);
        //     cs.sacarValor(joao, 1000, TarifaStrategy.ISENTA);
        //     System.out.println(joao.getSaldo());
        // }
        // catch(ContaInexistenteException e){
        //     System.out.println("\nErro ao carregar conta.\n\nDetalhes do erro: " + e.getMessage());
        // }
        // catch(SaldoInsuficienteException e){
        //     System.out.println(e.getMessage());
        // }


    }
}
