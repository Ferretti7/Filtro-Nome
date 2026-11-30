
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Lista de nomes
        List<String> nomes = List.of(
                "Ana",
                "Bruno",
                "Carlos",
                "Amanda",
                "Beatriz",
                "Arthur",
                "Daniel"
        );

        // Implementação da interface funcional usando Lambda
        FiltroNome filtro = nome -> nome.startsWith("A");

        // Filtragem utilizando Stream API
        System.out.println("Nomes que começam com a letra A:");

        nomes.stream()
                .filter(filtro::testar)
                .forEach(System.out::println);
    }
}
