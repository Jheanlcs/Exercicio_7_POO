package Questao_5;

public class Pessoa {
    private int idade;

    public Pessoa(int idade) throws IdadeInvalidaException {
        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException("Idade inválida!");
        }

        this.idade = idade;
    }
}
