package app;

/**
 *
 * @author joaoapassos
 */

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

import javax.swing.JOptionPane;

import exception.SaldoInsuficienteException;
import model.ContaCorrente;
import services.ContaService;

public class App {
    public static void main(String[] args){
        ContaService cs = new ContaService();
        List<ContaCorrente> contas, contasFiltradas;
        
        contas = cs.carregarContas("./src/resources/contas.txt");
        contasFiltradas = cs.filterBySaldo(contas, 5000);
        
        System.out.println("-----------------\n");
        contasFiltradas.forEach(System.out::println);
        
        System.out.println("-----------------\n");
        System.out.println("Saldo total das contas: R$" + cs.calcularSaldoTotal(contas));
        System.out.println("-----------------\n");

        cs.imprimirContasAgrupadasPorSaldo(contas);

        cs.imprimirContasAgrupadasPorSaldoPersonalizado(contasFiltradas, 10000.0, 11000.0);
    }
}
