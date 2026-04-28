// Nome: Samyr novaes de almeida vieira
// Matrícula: 1261934762

public class Exercicio02.java {

    public static int somarArray(int[] array) {
        int soma = 0;

        for (int i = 0; i < array.length; i++) {
            soma += array[i];
        }

        return soma;
    }

    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5};

        int resultado = somarArray(numeros);

        System.out.println("Soma: " + resultado);
    }
}