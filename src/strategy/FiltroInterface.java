package strategy;

/**
 *
 * @author joaoapassos
 */

import model.ContaCorrente;

import java.util.List;

public interface FiltroInterface {

    public List<ContaCorrente> aplicarFiltro(List<ContaCorrente> contas); 
}
