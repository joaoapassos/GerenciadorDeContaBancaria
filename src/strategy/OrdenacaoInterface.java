package strategy;

/**
 *
 * @author joaoapassos
 */

import model.ContaCorrente;

import java.util.List;

public interface OrdenacaoInterface {
    public List<ContaCorrente> aplicarOrdenacao(List<ContaCorrente> contas);
}
