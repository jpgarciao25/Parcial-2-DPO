package logica;

public class Parcial {
    public int potenciado(int base, int exponente) throws Exception {
        if (exponente < 0) {
            throw new Exception("El exponente no puede ser negativo");
        }
        if (exponente == 0) {
            return 1;
        }
        if (base == 0) {
            return 0;
        }
        int potencia = potenciado(base, exponente - 1);
        if (base != 0 && potencia > Integer.MAX_VALUE / base) {
            throw new Exception("El resultado supera el limite de enteros");
        }
        else {
            return base * potencia;
        }
    }
}
