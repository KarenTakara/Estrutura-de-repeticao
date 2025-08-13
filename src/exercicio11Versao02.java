import java.util.Scanner;

public class exercicio11Versao02 {
    public static void main(String[] args) {

        //Na versao um, ele possui um numero limite ex 20000000000

        Scanner sc = new Scanner(System.in);

        int numero, cont, divisor=0;
        System.out.println("Informe um número:");
        numero = sc.nextInt();

        for (cont = 2 ; cont < numero ; cont ++) {
            if (numero % cont == 0) {
                divisor++;
                break;
            }

        }

        if (divisor == 0) {
            System.out.println("Seu numero é primo");
        }
        else {
            System.out.println("Seu número nao é primo");
        }


    }
}
