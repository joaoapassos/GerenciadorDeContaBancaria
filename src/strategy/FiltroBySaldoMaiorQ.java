package strategy;

/**
 *
 * @author joaoapassos
 */

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import model.ContaCorrente;

public class FiltroBySaldoMaiorQ  implements FiltroInterface{

    private double value;

    public FiltroBySaldoMaiorQ(Number valor){
        this.value = valor.doubleValue();
    }

    @Override
    public List<ContaCorrente> aplicarFiltro(List<ContaCorrente> contas){
        Predicate<ContaCorrente> filtro = f -> f.getSaldo() >= this.value;
        
        return contas.stream().filter(filtro).collect(Collectors.toList());
    }
}
