import java.util.Scanner;

public class OperacionesAritmeticas {

    private int num1;
    private int num2;

    public int suma(int numero1, int numero2){
        int resultado;
        num1 = numero1;
        num2 = numero2;

        resultado = num1 + num2;
        return resultado;
    }

    public int resta(int numero1, int numero2){
        int resultado;
        num1 = numero1;
        num2 = numero2;

        resultado = num1 - num2;
        return  resultado;
    }

    public int multiplicacion(int numero1, int numero2){
        int resultado;
        num1 = numero1;
        num2 = numero2;

        resultado = num1 * num2;
        return resultado;
    }

    public double division(int numero1, int numero2){
        int resultado;
        num1 = numero1;
        num2 = numero2;

        if (num2 == 0) {
            throw new ArithmeticException("División por cero");
        }
        resultado = num1 / num2;
        return  (double) resultado;
    }

    public double resto(int numero1, int numero2){
        double resultado;
        num1 = numero1;
        num2 = numero2;

        if(num2 == 0){
            throw new ArithmeticException("Resto con divisor cero");
        }
        resultado = num1 % num2;
        return  resultado;
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int numero1, numero2;
        OperacionesAritmeticas calc = new OperacionesAritmeticas();

        try {
            System.out.println("Introduce operador aritmético: " +
                    "\n1. Suma." +
                    "\n2. Resta." +
                    "\n3. Multiplicación." +
                    "\n4. División" +
                    "\n5. Resto");
            String operador = sc.nextLine(); // leemos la opción como entero

            System.out.println("Introduce número 1");
            numero1 = sc.nextInt();

            System.out.println("Introduce número 2");
            numero2 = sc.nextInt();

            switch (operador){
                case "Suma":

                    System.out.println(calc.suma(numero1, numero2));
                    break;
                case "Resta":

                    System.out.println(calc.resta(numero1, numero2));
                    break;
                case "Multiplicación":
                    System.out.println("Introduce número 1");
                    numero1 = sc.nextInt();

                    System.out.println("Introduce número 2");
                    numero2 = sc.nextInt();

                    System.out.println(calc.multiplicacion(numero1, numero2));
                    break;
                case "División":
                    System.out.println("Introduce número 1");
                    numero1 = sc.nextInt();

                    System.out.println("Introduce número 2");
                    numero2 = sc.nextInt();

                    System.out.println(calc.division(numero1, numero2));
                    break;
                case "Resto":
                    System.out.println("Introduce número 1");
                    numero1 = sc.nextInt();

                    System.out.println("Introduce número 2");
                    numero2 = sc.nextInt();

                    System.out.println(calc.resto(numero1, numero2));
            }
        }catch (Exception e){
            System.out.println("Hubo un error: " + e.getMessage());
        }

    }
}
