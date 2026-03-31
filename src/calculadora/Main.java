package calculadora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();
        int numeroMenu = 0;
        double numero1;
        double numero2;

        calculadora.cargarHistorial();


        do {

            numeroMenu = mostrarMenu(entrada);
            switch (numeroMenu){
                case 1:
                    System.out.println("Digite los numeros que desea sumar");
                    realizarOperacion(entrada, calculadora, TipoOperacion.SUMA);
                    break;
                case 2:
                    System.out.println("Digite los numeros que desea restar");
                    realizarOperacion(entrada, calculadora, TipoOperacion.RESTA);
                    break;
                case 3:
                    System.out.println("Digite los numeros que desea multiplicar");
                    realizarOperacion(entrada, calculadora, TipoOperacion.MULTIPLICACION);
                    break;
                case 4:
                    System.out.println("Digite los numeros que desea dividir");
                    realizarOperacion(entrada, calculadora, TipoOperacion.DIVISION);
                    break;
                case 5:
                    calculadora.mostrarHistorial();
                    break;
                case 6:
                case 7:
                    calculadora.guardarHistorial();
                    break;
                default:
                    System.out.println("Digite una opcion valida");
            }

        } while(numeroMenu != 7);


    }

    public static int mostrarMenu(Scanner entrada){

        int numeroDigitado;

        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicacion");
        System.out.println("4. Division");
        System.out.println("5. Ver historial");
        System.out.println("6. Guardar historial");
        System.out.println("7. Salir");
        numeroDigitado = entrada.nextInt();
        return numeroDigitado;
    }

    public static void realizarOperacion(Scanner entrada, Calculadora calculadora, TipoOperacion tipo){

        try{
            double num1 = entrada.nextDouble();
            double num2 = entrada.nextDouble();
            calculadora.agregarOperacion(num1, num2, tipo);
            Operacion resultado = calculadora.obtenerUltimaOperacion();
            if(resultado != null) System.out.println(resultado);
        } catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }

    }

}
