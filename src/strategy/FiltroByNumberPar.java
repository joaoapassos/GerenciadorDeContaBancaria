package strategy;

/**
 *
 * @author joaoapassos
 */

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import model.ContaCorrente;

public class FiltroByNumberPar implements FiltroInterface{
    
    @Override
    public List<ContaCorrente> aplicarFiltro(List<ContaCorrente> contas){
        Predicate<ContaCorrente> filtro = f -> (f.getNumero()%2) == 0;
        
        return contas.stream().filter(filtro).collect(Collectors.toList());
    }
}