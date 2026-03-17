package prueba1;
import java.util.Scanner;
public class suma {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Introduce primer número: ");
        int num1 = sc.nextInt();

        System.out.print("Introduce segundo número: ");
        int num2 = sc.nextInt();

        int resultado = num1 + num2;

        System.out.println("La suma es: " + resultado);	

	}

}
