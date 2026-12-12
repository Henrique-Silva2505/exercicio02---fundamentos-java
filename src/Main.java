/*
Exercício 02 - Escreva um código que receba o tamanho do lado de um quadrado,
calcule sua área e exiba na tela.
Fórmula: área = lado x lado

Caso queira colocar ponto em numeros, como, 4.5 no teste, deve-se utilizar:
var scanner = new Scanner(System.in).useLocale(Locale.US);
 */
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.println("Informe o tamanho do lado de um quadrado:");
        var squareSide = scanner.nextDouble();

        var area = squareSide * squareSide;
        System.out.printf("A área de seu quadrado é igual a %s\n", area);

        scanner.close();
    }
}