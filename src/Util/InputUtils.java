package Util;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputUtils {

    private static final Scanner scanner = new Scanner(System.in);

    // Lê um número inteiro com tratamento de erro
    public static int lerInt(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                int valor = scanner.nextInt();
                scanner.nextLine(); // consome o \n
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite um número inteiro!");
                scanner.nextLine();
            }
        }
    }

    // Lê um número double com tratamento de erro
    public static double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                double valor = scanner.nextDouble();
                scanner.nextLine(); // consome o \n
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Use ponto para decimais!");
                scanner.nextLine();
            }
        }
    }

    // Lê uma string (nome, titular, etc.)
    public static String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }
}
