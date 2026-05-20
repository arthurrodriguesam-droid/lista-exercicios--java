import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> lista = new ArrayList<>();
        int opcao = 0;

        while (opcao != 4) {
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            if (opcao == 1) {
                lista.add(scanner.nextLine());
            } else if (opcao == 2) {
                for (int i = 0; i < lista.size(); i++) {
                    System.out.println(i + ". " + lista.get(i));
                }
            } else if (opcao == 3) {
                int indice = scanner.nextInt();
                if (indice >= 0 && indice < lista.size()) {
                    lista.remove(indice);
                }
            }
        }
    }
}