import java.util.function.Supplier;

public class EjemploSupplier {
    public static void main(String[] args) {

        // Supplier: genera un número aleatorio entre 1 y 10
        Supplier<Integer> generarNumero = () -> (int)(Math.random() * 10) + 1;

        System.out.println("Número generado: " + generarNumero.get());
        System.out.println("Otro número: " + generarNumero.get());
    }
}
