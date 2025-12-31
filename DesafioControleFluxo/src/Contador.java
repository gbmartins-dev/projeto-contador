import java.util.Scanner;
import java.util.Locale;

public class Contador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Digite o primeiro parâmetro: ");
        int parametroUm = sc.nextInt();
        System.out.print("Digite o segundo parâmetro: ");
        int parametroDois = sc.nextInt();
        sc.close();

        try {
            contar(parametroUm, parametroDois);
        } catch(ParametrosInvalidosException error) {
            System.err.println(error.getMessage());
        }
    }

    static void contar(int primeiro, int segundo) {
        if(primeiro > segundo) {
            throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior que o primeiro.");
        } else {
            int contar = segundo - primeiro;
            for(int i = 0; i < contar; i++) {
                System.out.printf("Imprimindo o número %d\n", (i+1));
            }
        }
    }
}
