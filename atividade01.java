import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double[] notas = new double[8];

        System.out.println("Digite as 8 notas do aluno:");

        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = entrada.nextDouble();
        }

        // Médias bimestrais
        double media1Bim = notas[0];
        double media2Bim = notas[1];
        double media3Bim = notas[2];
        double media4Bim = notas[3];
        double media5Bim = notas[4];
        double media6Bim = notas[5];
        double media7Bim = notas[6];
        double media8Bim = notas[7];

        // Médias semestrais
        double mediaSemestre1 = (notas[0] + notas[1] + notas[2] + notas[3]) / 4;
        double mediaSemestre2 = (notas[4] + notas[5] + notas[6] + notas[7]) / 4;

        // Média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        System.out.println("\nResultado:");
        System.out.println("1º Bimestre: " + media1Bim);
        System.out.println("2º Bimestre: " + media2Bim);
        System.out.println("3º Bimestre: " + media3Bim);
        System.out.println("4º Bimestre: " + media4Bim);
        System.out.println("1º Semestre: " + mediaSemestre1);
        System.out.println("-----------------------");
        System.out.println("5º Bimestre: " + media5Bim);
        System.out.println("6º Bimestre: " + media6Bim);
        System.out.println("7º Bimestre: " + media7Bim);
        System.out.println("8º Bimestre: " + media8Bim);
        System.out.println("2º Semestre: " + mediaSemestre2);
        System.out.println("-----------------------");
        System.out.println("Média Final: " + mediaFinal);

        entrada.close();
    }
}

