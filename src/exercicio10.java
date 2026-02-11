import java.util.HashMap;

public class exercicio10 {
    public static void main(String[] args) {

        HashMap<String, String[]> contatos = new HashMap<>();

        contatos.put("João", new String[]{"9999-1111", "joao@email.com"});
        contatos.put("Maria", new String[]{"9999-2222", "maria@email.com"});
        contatos.put("Pedro", new String[]{"9999-3333", "pedro@email.com"});
        contatos.put("Ana", new String[]{"9999-4444", "ana@email.com"});

        System.out.println("=== AGENDA ===");

        for (String nome : contatos.keySet()) {
            String[] dados = contatos.get(nome);
            System.out.println(nome + " - Tel: " + dados[0] + " - Email: " + dados[1]);
        }
    }
}
