import java.util.function.Consumer;

public class EjemploConsumer {
    public static void main(String[] args) {

        // Consumer: imprime un mensaje en mayúsculas
        Consumer<String> imprimirMayus = texto ->
                System.out.println(texto.toUpperCase());

        imprimirMayus.accept("hola mundo");
        imprimirMayus.accept("interfaces funcionales");
    }
}
