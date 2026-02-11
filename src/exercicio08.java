import java.util.HashMap;

    public class exercicio08 {
        public static void main(String[] args) {

            HashMap<String, String> capitais = new HashMap<>();

            capitais.put("Brasil", "Brasília");
            capitais.put("França", "Paris");
            capitais.put("Itália", "Roma");
            capitais.put("Espanha", "Madri");

            String capitalBusca = "Roma";
            boolean encontrada = false;

            for (String pais : capitais.keySet()) {
                if (capitais.get(pais).equals(capitalBusca)) {
                    System.out.println("A capital " + capitalBusca + " pertence a: " + pais);
                    encontrada = true;
                }
            }

            if (!encontrada) {
                System.out.println("Capital não encontrada.");
            }
        }
    }

