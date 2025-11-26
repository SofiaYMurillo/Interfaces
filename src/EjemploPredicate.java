import java.util.function.Predicate;

public class EjemploPredicate {
    public static void main(String[] args) {

        // Predicate: verifica si un número es par
        Predicate<Integer> esPar = numero -> numero % 2 == 0;

        System.out.println("¿4 es par?: " + esPar.test(4));
        System.out.println("¿7 es par?: " + esPar.test(7));
    }
}
