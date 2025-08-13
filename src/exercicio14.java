import java.util.Scanner;

public class exercicio14 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n;
        double y =0;

        System.out.println("Informe um número");
        n = sc.nextInt();

        for (int cont = 1; cont <= n; cont++ ){
            if (cont % 2 == 0) {
                y= y - 1.0 / n;
            }
            else {
                y = y + 1.0 / cont;    //int divide por inteiro eh inteiro, e o resultado no final nao pode ser so inteirio
            }
        }


        System.out.println( + y);
    }


}
