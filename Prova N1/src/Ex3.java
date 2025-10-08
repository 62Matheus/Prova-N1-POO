import java.util.Scanner;
public class Ex3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String nome, opr = "", MmediaN="", mMediaN="";
        double n1, n2, media = 0.0, mediaT = 0.0, Mmedia =-1, mMedia = 11;
        int qtdAapr = 0, qtdArep = 0, qtdAex = 0, TotalA = 0;

        while (!opr.equalsIgnoreCase("nao")) {

                System.out.println("----Dados----");

                System.out.println("Informe o nome do aluno: ");
                nome = entrada.nextLine();

                System.out.println(nome + " Informe a nota N1: ");
                n1 = entrada.nextDouble();

                while (n1 < 0 || n1 > 10) {
                    System.out.println("Nota inválida. Tente novamente: ");
                    n1 = entrada.nextDouble();
                }

                System.out.println(nome + " Informe a nota N2: ");
                n2 = entrada.nextDouble();

                while (n2 < 0 || n2 > 10) {
                    System.out.println("Nota inválida. Tente novamente: ");
                    n2 = entrada.nextDouble();
                }

                media = (n1 + n2) / 2;

                System.out.println(nome + "\nobteve média: " + media);

                if (media <= 4) {
                    System.out.println("Situação: Reprovado.");
                    qtdArep++;
                } else if (media >= 4.1 && media <= 6) {
                    System.out.println("Situação: Exame.");
                    qtdAex++;

                } else if (media >= 6.1 && media <= 10) {
                    System.out.println("Situação: Aprovado.");
                    qtdAapr++;
                }

                mediaT += media;
                TotalA++;

                if (media > Mmedia) {
                    Mmedia = media;
                    MmediaN = nome;

                }
                if (media < mMedia) {
                    mMedia = media;
                    mMediaN = nome;
                }

                entrada.nextLine();
                System.out.println("\nDeseja continuar a coleta de dados da turma? (sim, nao)");
                opr = entrada.nextLine();
            }

        mediaT = mediaT / TotalA;

            System.out.println("\n----Resultado----");
            if(TotalA > 0){
            System.out.println("Total de Alunos: " + TotalA);
            System.out.println("Quantidade de alunos Aprovados: " + qtdAapr);
            System.out.println("Quantidade de alunos Reprovados: " + qtdArep);
            System.out.println("Quantidade de alunos em Exame: " + qtdAex);

            System.out.printf("Média da classe: %.2f%n", mediaT);
            System.out.println("Maior média dos alunos: " + Mmedia + " do aluno " + MmediaN);
            System.out.println("Menor média dos alunos: " + mMedia + " do aluno " + mMediaN);

            }
            else {
            System.out.println("Nenhum aluno foi registrado!");

            }
    }
}
