import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Carro> listaDeCarros = new ArrayList<>();

        listaDeCarros.add(new Honda("Civic"));
        listaDeCarros.add(new Toyota("Corolla"));

        for (Carro carro : listaDeCarros) {
            carro.ligar();
        }
    }
}
