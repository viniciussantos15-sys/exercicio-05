import java.util.HashMap;

public class exercicio09 {
    public static void main(String[] args) {

        HashMap<String, Integer> lista = new HashMap<>();

        lista.put("Pão", 2);
        lista.put("Leite", 1);
        lista.put("Ovos", 12);
        lista.put("Queijo", 1);
        lista.put("Manteiga", 1);

        System.out.println("=== LISTA DE COMPRAS ===");

        for (String item : lista.keySet()) {
            System.out.println(item + " - Quantidade: " + lista.get(item));
        }
    }
}