public class Calculadora {

    public static void main (String args[]) {

         int notaPortugues = 10;
         int notaMatematica = 2;
         int notaGeografia = 5;
         int notaHistoria = 5;

        int mediaNotas = (notaPortugues + notaMatematica + notaGeografia + notaHistoria) / 4;

        if (mediaNotas >= 7) {
            System.out.println("Você foi aprovado com média: " + mediaNotas);
        } else {
            System.out.println("Sinto muito, mas sua média: " + mediaNotas + ", não é suficiente para aprovação");
        }
            }

}
