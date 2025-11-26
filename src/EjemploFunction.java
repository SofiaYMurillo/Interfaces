import java.util.function.Function;

public class EjemploFunction {
    public static void main(String[] args) {

        // Function: calcula el doble de un número
        Function<Integer, Integer> alDoble = n -> n * 2;

        System.out.println("El doble de 6 es: " + alDoble.apply(6));
        System.out.println("El doble de 10 es: " + alDoble.apply(10));
    }
}
