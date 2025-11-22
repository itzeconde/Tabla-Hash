import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;

public class TablaHash {
    
    // Atributos
    private int tamaño;
    private LinkedList<String>[] tabla;
   
    //  crear la tabla
    public TablaHash(int tamaño) {
        this.tamaño = tamaño;
        this.tabla = (LinkedList<String>[]) new LinkedList[tamaño];
    }
    
    // Calcular posición 
    private int calcularPosicion(String dato) {
        int suma = 0;
        for (int i = 0; i < dato.length(); i++) {
            suma = suma + dato.charAt(i);
        }
        return suma % tamaño;
    }
    
    // Agregar dato a la tabla
    public void agregar(String dato) {
        int posicion = calcularPosicion(dato);
        
        if (tabla[posicion] == null) {
            tabla[posicion] = new LinkedList<>();
        }
        
        tabla[posicion].add(dato);
    }
    
    // Mostrar tabla
    public void mostrar() {
        for (int i = 0; i < tamaño; i++) {
            System.out.print(i + ": ");
            
            if (tabla[i] != null) {
                for (String dato : tabla[i]) {
                    System.out.print(dato + " -> ");
                }
            }
            
            System.out.println();
        }
    }
    
    // Crear salida para guardar en archivo
    public String[] crearSalida() {
        String[] salida = new String[tamaño];
        
        for (int i = 0; i < tamaño; i++) {
            salida[i] = i + ": ";
            
            if (tabla[i] != null) {
                for (String dato : tabla[i]) {
                    salida[i] = salida[i] + dato + " -> ";
                }
            }
        }
        
        return salida;
    }
    
    public static void main(String[] args) throws IOException {
        Files archivos = new Files();
        BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));
        
        // Leer archivo
        System.out.print("Archivo de entrada: ");
        String nombreEntrada = lector.readLine();
        String[] datos = archivos.fileToStringArray(nombreEntrada);
        
        // Crear tabla hash de tamaño 10
        TablaHash tabla = new TablaHash(10);
        
        // Insertar cada dato
        for (int i = 0; i < datos.length; i++) {
            tabla.agregar(datos[i]);
        }
        
        // Mostrar resultado
        System.out.println("\nTabla Hash:");
        tabla.mostrar();
        
        // Guardar en archivo
        System.out.print("\nArchivo de salida: ");
        String nombreSalida = lector.readLine();
        archivos.writeStringArrayToFile(nombreSalida, tabla.crearSalida());
       
    }
}