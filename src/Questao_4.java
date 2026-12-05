import java.util.Scanner;
public class Questao_4 {

    public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int[] numeros = new int[5];

            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Digite um número: ");
                numeros[i] = sc.nextInt();
            }

            System.out.print("Digite o índice: ");
            int indice = sc.nextInt();

            try {
                System.out.println(numeros[indice]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Índice inválido!");
            }

            sc.close();
        }
    }
}
