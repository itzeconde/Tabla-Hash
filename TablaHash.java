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
}