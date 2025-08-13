import java.util.Scanner;

public class exercicio11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, cont, divisor=0;
        System.out.println("Informe um número:");
        numero = sc.nextInt();

        for (cont = 1 ; cont <= numero ; cont ++) {
            if (numero % cont == 0) {
                divisor++;
            }

        }

        if (divisor == 2) {
            System.out.println("Seu numero é primo");
        }
        else {
            System.out.println("Seu número nao é primo");
        }


    }
}
