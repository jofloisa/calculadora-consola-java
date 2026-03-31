package calculadora;

import java.io.*;
import java.util.ArrayList;

public class Calculadora {

    private static final String NOMBRE_ARCHIVO = "historial.txt";

    private ArrayList<Operacion> historial;

    public Calculadora(){
        this.historial = new ArrayList<>();
    }

    public void agregarOperacion(double numero1, double numero2, TipoOperacion tipo){
        Operacion operacion = new Operacion(numero1, numero2, tipo);
        historial.add(operacion);
    }

    public void mostrarHistorial(){
        if(historial.isEmpty()){
            System.out.println("El historial esta vacio, debes hacer una para que se guarde en el historial");
        } else {
            for(Operacion i: historial){
                System.out.println(i);
            }
        }
    }

    public void guardarHistorial(){

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(NOMBRE_ARCHIVO))){

            for(Operacion i: historial){
                writer.write(i.toString());
                writer.newLine();
            }

        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    public void cargarHistorial(){

        File archivo = new File(NOMBRE_ARCHIVO);
        if(!archivo.exists()) return;

        try(BufferedReader reader = new BufferedReader(new FileReader(NOMBRE_ARCHIVO))){

            String linea;
            while((linea = reader.readLine()) != null){
                String[] partes = linea.split(" ");
                double numero1 = Double.parseDouble(partes[0]);
                double numero2 = Double.parseDouble(partes[2]);
                TipoOperacion tipo = switch (partes[1]){
                    case "+" -> TipoOperacion.SUMA;
                    case "-" -> TipoOperacion.RESTA;
                    case "*" -> TipoOperacion.MULTIPLICACION;
                    case "/" -> TipoOperacion.DIVISION;
                    default -> throw new Exception("Error");
                };
                Operacion operacion = new Operacion(numero1, numero2, tipo);
                historial.add(operacion);
            }

        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    public Operacion obtenerUltimaOperacion(){
        if(historial.isEmpty()){
            return null;
        }
        return historial.get(historial.size() - 1);
    }

}
