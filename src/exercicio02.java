public class exercicio02 {
    public static void main(String[] args) {

        String[] nomes = {"João", "Maria", "Pedro", "Ana", "Amanda"};

        int contador = 0;

        for (String nome : nomes) {
            System.out.println(nome);

            if (nome.startsWith("A")) {
                contador++;
            }
        }

        System.out.println("Nomes que começam com A: " + contador);
    }
}
