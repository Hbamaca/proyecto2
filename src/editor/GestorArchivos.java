package editor;

import java.io.*;

public class GestorArchivos {

    public void guardarArchivo(String nombreArchivo, String contenido) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo));
        bw.write(contenido);
        bw.close();
    }

    public String abrirArchivo(String nombreArchivo) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
        StringBuilder contenido = new StringBuilder();
        String linea;

        while ((linea = br.readLine()) != null) {
            contenido.append(linea).append("\n");
        }

        br.close();
        return contenido.toString();
    }
}