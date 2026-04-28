//Nome: Jonathan Espindola
//Matrícula: 1252211620392

public class App {

    public static int somarArray(int[] numeros) {
        int soma = 0;
        for (int i = 0; i < numeros.length; i++) {
           soma = soma + numeros[i];
        }
        return soma;

    }

    public static void main(String[] args) throws Exception {
        int[] valores = {1, 2, 3, 4, 5};
        int resultado = somarArray(valores);

        System.out.println("soma: " + resultado);

    }
}