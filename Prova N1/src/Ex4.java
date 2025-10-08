import java.util.Scanner;
public class Ex4 {
    public static double DE(TesteEx4 A, TesteEx4 B) {
        double dx = B.getX() - A.getX();
        double dy = B.getY() - A.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe as coordenadas do ponto A: ");
        System.out.print("xa: "); double xa = entrada.nextDouble();

        System.out.print("ya: "); double ya  = entrada.nextDouble();

        System.out.println("\n Informe as coordenadas do ponto B: ");
        System.out.print("xb: "); double xb = entrada.nextDouble();

        System.out.print("yb: "); double yb = entrada.nextDouble();


        TesteEx4 A = new TesteEx4(xa, ya);

        TesteEx4 B = new TesteEx4(xb, yb);


        double distancia = DE(A, B);

        System.out.printf("\n A distância entre os pontos " + A + " e " + B +  " é: %.3f%n", distancia);

    }
 }
