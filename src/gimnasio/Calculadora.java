package gimnasio;

import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        System.out.println("Haz una operacion con dos enteros: ");
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        char op = sc.next().charAt(0);
        double b = sc.nextDouble();
        switch (op) {
            case '+':
                System.out.println(a + b);
                break;
            case '-':
                System.out.println(a - b);
                break;
            case '/':

                if (b == 0) {
                    System.out.println("No se puede dividir entre 0 ");
                } else {
                    System.out.println(a / b);
                }
                break;
            case '*':
                System.out.println(a * b);
                break;
            default:
                System.out.println("Operador no válido");
        }
    }


}


