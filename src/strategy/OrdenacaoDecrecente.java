package strategy;

/**
 *
 * @author joaoapassos
 */

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import model.ContaCorrente;

public class OrdenacaoDecrecente implements OrdenacaoInterface{
    
    @Override
    public List<ContaCorrente> aplicarOrdenacao(List<ContaCorrente> contas) {
        Comparator<ContaCorrente> ordenacao = (c1, c2) -> Double.compare(c2.getSaldo(), c1.getSaldo());
        List<ContaCorrente> ordenados = new ArrayList<>(contas);
        ordenados.sort(ordenacao);
        return ordenados;
    }
}
