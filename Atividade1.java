import java.util.Scanner;

public class Atividade1 {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        double notas[] = new double[8];

        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a " + (i + 1) + "ª nota do aluno: ");
            notas[i] = sc.nextDouble();
        }

        double mediaBimestre1 = (notas[0] + notas[1]) / 2;
        double mediaBimestre2 = (notas[2] + notas[3]) / 2;
        double mediaBimestre3 = (notas[4] + notas[5]) / 2;
        double mediaBimestre4 = (notas[6] + notas[7]) / 2;

        double semestre1 = (mediaBimestre1 + mediaBimestre2) / 2;
        double semestre2 = (mediaBimestre3 + mediaBimestre4) / 2;

        double mediaFinal = (semestre1 + semestre2) / 2;

        System.out.println("\n----- Resultados -----");
        System.out.println("1º Bimestre: " + mediaBimestre1);
        System.out.println("2º Bimestre: " + mediaBimestre2);
        System.out.println("1º Semestre: " + semestre1);
        System.out.println("-------------------------");
        System.out.println("3º Bimestre: " + mediaBimestre3);
        System.out.println("4º Bimestre: " + mediaBimestre4);
        System.out.println("2º Semestre: " + semestre2);
        System.out.println("-------------------------");
        System.out.println("Média Final: " + mediaFinal);

        sc.close();

    }
}
