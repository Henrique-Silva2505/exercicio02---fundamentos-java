# Cálculo da Área do Quadrado — Java

Este projeto oferece uma implementação mínima em **Java** para calcular a área de um quadrado a partir do valor do lado informado pelo usuário no console.

## Conceitos e Recursos Utilizados

- **[Java (`Scanner`)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Scanner.html)** para leitura de dados via entrada padrão (`System.in`).
- **Inferência de tipo (`var`)** e tipo primitivo **`double`** para suportar números inteiros e decimais.
- **Operadores aritméticos (`*`)** e saída formatada com `System.out.printf`.

## Como funciona

O programa solicita o tamanho do lado do quadrado, realiza o cálculo utilizando a fórmula `área = lado * lado` e exibe o resultado no console:

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.println("Informe o tamanho do lado de um quadrado:");
        var ladoQuadrado = scanner.nextDouble();

        var area = ladoQuadrado * ladoQuadrado;
        System.out.printf("A área de seu quadrado é igual a %s\n", area);

        scanner.close();
    }
}
