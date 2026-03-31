package calculadora;

public class Operacion {

    private double numero1;
    private double numero2;
    private TipoOperacion tipo;
    private double resultado;

    public Operacion(double numero1, double numero2, TipoOperacion tipo){
        this.numero1 = numero1;
        this.numero2 = numero2;
        this.tipo = tipo;
        this.resultado = calcularResultado();
    }

    public double calcularResultado() throws ArithmeticException, IllegalArgumentException{

        switch (this.tipo){
            case SUMA:
                return numero1 + numero2;
            case RESTA:
                return numero1 - numero2;
            case MULTIPLICACION:
                return numero1 * numero2;
            case DIVISION:
                if(numero2 == 0){
                    throw new ArithmeticException("No puedes dividir un numero entre 0");
                } else {
                    return numero1 / numero2;
                }
            default:
                throw new IllegalArgumentException("Operacion no valida");
        }
    }

    @Override
    public String toString(){
        String simbolo = switch (this.tipo) {
            case SUMA -> "+";
            case RESTA -> "-";
            case MULTIPLICACION -> "*";
            case DIVISION -> "/";
        };
        return numero1 + " " + simbolo + " " + numero2 + " = " + resultado;
    }

}
