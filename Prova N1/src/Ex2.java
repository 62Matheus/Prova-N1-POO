import java.util.Scanner;
public class Ex2 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        double x0, y0;
        double a, b, c;
        double distancia;

        System.out.println("----Distância de um ponto a uma reta----");

        System.out.print("Informe x0: ");
        x0 = entrada.nextDouble();

        System.out.print("Informe y0: ");
        y0 = entrada.nextDouble();

        System.out.print("Informe o coeficiente a da reta: ");
        a = entrada.nextDouble();

        System.out.print("Informe o coeficiente b da reta: ");
        b = entrada.nextDouble();

        System.out.print("Informe o coeficiente c da reta: ");
        c = entrada.nextDouble();


        distancia = Math.abs(a * x0 + b * y0 + c) / Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

        System.out.println("\n----Resultado----");
        System.out.printf("\n A distância entre o ponto (%.2f e %.2f) e a reta %.2fx + %.2fy + %.2f = 0 é: %.2f\n", x0, y0, a, b, c, distancia);

    }
}
