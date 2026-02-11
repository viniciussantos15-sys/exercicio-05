import java.util.ArrayList;

public class exercicio05 {
    public static void main(String[] args) {

        ArrayList<String> frutas = new ArrayList<>();

        frutas.add("Maçã");
        frutas.add("Banana");
        frutas.add("Laranja");
        frutas.add("Morango");

        System.out.println("Lista original:");
        for (String fruta : frutas) {
            System.out.println(fruta);
        }

        frutas.remove(1);

        System.out.println("\nLista após remoção:");
        for (String fruta : frutas) {
            System.out.println(fruta);
        }
    }
}