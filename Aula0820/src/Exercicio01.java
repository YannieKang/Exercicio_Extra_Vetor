import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Qtd");
        int[] numero = new int[in.nextInt()];

        int antes = 0;
        int depois;

        for (int i = 0; i < numero.length; i++){
            System.out.println("Digite um número --> ");
            numero[i] = in.nextInt();
        }

        if (numero.length == 1 || numero.length == 2){
            System.out.println("Serrilhado");
        } else {
            for (int i = 1; i < numero.length; i++) {
                if (numero[i-1] < numero[i]){
                    depois = 1;
                } else {
                    depois = 2;
                }

                if (antes != 0){
                    if (antes == depois){
                        System.out.println("Não é serrilhado");
                        break;
                    } else {
                        if (i+1 == numero.length){
                            System.out.println("Serrilhado");
                        }
                    }
                }
                antes = depois;
            }
        }
    }
}
