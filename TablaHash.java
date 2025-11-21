import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;

public class TablaHash {

    private class Entrada {
        String valor;

        Entrada(String valor) {
            this.valor = valor;
        }
    }

    private int tam;
    private LinkedList<Entrada>[] tabla;

    @SuppressWarnings("unchecked")
    public TablaHash(int tam) {
        this.tam = tam;
        this.tabla = (LinkedList<Entrada>[]) new LinkedList[tam];
    }

    private int funcionHash(String s) {
        int suma = 0;
        for (char c : s.toCharArray()) {
            suma += c;
        }
        return suma % tam;
    }

    public void insertar(String s) {
        int indice = funcionHash(s);

        if (tabla[indice] == null) {
            tabla[indice] = new LinkedList<>();
        }

        tabla[indice].add(new Entrada(s));
    }

    public String[] generarSalida() {
        String[] salida = new String[tam];

        for (int i = 0; i < tam; i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(i).append(": ");

            if (tabla[i] != null) {
                for (Entrada e : tabla[i]) {
                    sb.append(e.valor).append(" -> ");
                }
            }

            salida[i] = sb.toString();
        }

        return salida;
    }

    public static void main(String[] args) throws IOException {

        Files files = new Files();
        BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));

        // Leer archivo de entrada
        System.out.println("Nombre del archivo a leer:");
        String archivoEntrada = bufer.readLine();

        String[] datos = files.fileToStringArray(archivoEntrada);

        // Crear hash
        TablaHash hash = new TablaHash(10);

        for (String s : datos) {
            hash.insertar(s);
        }

        // Mostrar en pantalla
        System.out.println("TABLA HASH");
        String[] salidaConsola = hash.generarSalida();
        for (String linea : salidaConsola)
            System.out.println(linea);

        // Guardar en archivo
        System.out.println("\nNombre del archivo de salida:");
        String archivoSalida = bufer.readLine();

        files.writeStringArrayToFile(archivoSalida, hash.generarSalida());
    }
}
