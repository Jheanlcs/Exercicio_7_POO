package Questao_5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a idade: ");
        int idade = sc.nextInt();

        try {
            Pessoa pessoa = new Pessoa(idade);
            System.out.println("Idade válida!");
        } catch (IdadeInvalidaException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
