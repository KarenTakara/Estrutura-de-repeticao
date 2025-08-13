import java.util.Scanner;

public class exercicio14versao2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n, sinal =1;
        double y =0;

        System.out.println("Informe um número");
        n = sc.nextInt();

        for (int cont = 1; cont <= n; cont++ ){
           y = y + 1.0 / cont * sinal;
           sinal = sinal * -1;

        }


        System.out.println( + y);
    }


}
