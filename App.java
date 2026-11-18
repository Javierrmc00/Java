import java.util.Scanner;
 
 
public class App {
 
 
    public static void main(String[] args) {
        for(;;) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Introduce el primer número: ");
            double num1 = sc.nextDouble();
            System.out.println("Introduce el segundo número: ");
            double num2 = sc.nextDouble();
            System.out.println("Introduce la operación a realizar (1. Sumar / 2. Restar / 3. Multiplicar / 4. Dividir): ");
            int operacion = sc.nextInt();
            double resultado = 0;
            switch (operacion) {
                case 1:
                    resultado = num1 + num2;
                    break;
                case 2:
                    resultado = num1 - num2;
                    break;
                case 3:

                case 4:

                    } else {
                        System.out.println("No se puede dividir entre cero.");
                        continue;
                    }
                    break;
                default:
                    System.out.println("Operación no válida.");
                    continue;
            }
            System.out.println("El resultado es: " + resultado);
            sc.close();
        }





    }   

}