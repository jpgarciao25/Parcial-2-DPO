package presentacion;

import logica.Parcial;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {

    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    Parcial parcial = new Parcial();

    try {
        System.out.print("Ingrese la base: ");
        int base = Integer.parseInt(reader.readLine());
        System.out.print("Ingrese el exponente: ");
        int exponente = Integer.parseInt(reader.readLine());
        int resultado = parcial.potenciado(base, exponente);
        System.out.println("El resultado es: " + resultado);
    } catch (NumberFormatException e) {
        System.out.println("Error: Entrada no válida. Por favor, ingrese números enteros.");
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}
}
