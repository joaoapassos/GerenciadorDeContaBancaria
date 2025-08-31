package strategy;

/**
 *
 * @author joaoapassos
 */

public enum TarifaStrategy {
    FIXA{
        public double aplicar(double valor) {return valor+10;}
    },
    PERCENTUAL {
        public double aplicar(double valor) {return valor*1.01;}
    },
    ISENTA {
        public double aplicar(double valor) {return valor;}
    };

    public abstract double aplicar(double valor);
}
