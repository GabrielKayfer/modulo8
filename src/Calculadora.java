import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a nota de Português: ");
        int notaPortugues = scanner.nextInt();

        System.out.print("Digite a nota de Matemática: ");
        int notaMatematica = scanner.nextInt();

        System.out.print("Digite a nota de Geografia: ");
        int notaGeografia = scanner.nextInt();

        System.out.print("Digite a nota de História: ");
        int notaHistoria = scanner.nextInt();

        int mediaNotas = (notaPortugues + notaMatematica + notaGeografia + notaHistoria) / 4;

        if (mediaNotas >= 7) {
            System.out.println("Você foi aprovado com média: " + mediaNotas);
        } else {
            System.out.println("Sinto muito, mas sua média: " + mediaNotas + " não é suficiente para aprovação");
        }

        scanner.close();
    }
}