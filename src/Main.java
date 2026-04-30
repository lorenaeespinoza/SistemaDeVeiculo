import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Veiculo> lista = new ArrayList<>();
        lista.add(new Carro("FVK4699", "byd", 4));
        lista.add(new Moto("FVK4699", "biz", 1200));
        lista.add(new Carro("fvk98765", "Cronos", 4));

        for (Veiculo veiculo : lista){
            System.out.println(veiculo);
        }
    }
}
