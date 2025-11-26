import java.util.function.*;

public class TodasInterfaces {
    public static void main(String[] args) {

        // 1️⃣ PREDICATE: validar si un número es mayor a 10
        Predicate<Integer> mayorA10 = n -> n > 10;

        // 2️⃣ FUNCTION: convertir un número a su cuadrado
        Function<Integer, Integer> alCuadrado = n -> n * n;

        // 3️⃣ CONSUMER: imprimir un mensaje decorado
        Consumer<String> imprimir = msg -> System.out.println(">>> " + msg);

        // 4️⃣ SUPPLIER: generar un número aleatorio entre 1 y 5
        Supplier<Integer> generarNumero = () -> (int) (Math.random() * 5) + 1;

        // ---------------------------
        // EJECUCIÓN
        // ---------------------------

        int numero = generarNumero.get(); // usamos el Supplier

        imprimir.accept("Número generado: " + numero); // Consumer

        if (mayorA10.test(numero)) { // Predicate
            imprimir.accept("Es mayor a 10");
        } else {
            imprimir.accept("No es mayor a 10");
        }

        int cuadrado = alCuadrado.apply(numero); // Function

        imprimir.accept("Su cuadrado es: " + cuadrado);
    }
}
