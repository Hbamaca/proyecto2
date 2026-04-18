package editor;

import java.util.Scanner;

public class MenuConsola {

    private EditorTexto editor;
    private HistorialCambios historial;
    private GestorArchivos archivos;
    private Scanner sc;

    public MenuConsola() {
        editor = new EditorTexto();
        historial = new HistorialCambios();
        archivos = new GestorArchivos();
        sc = new Scanner(System.in);
    }

    private void mostrarMenu() {
        System.out.println("\n=========== EDITOR DE TEXTO (POO) ===========");
        System.out.println("1. Insertar texto");
        System.out.println("2. Mostrar texto");
        System.out.println("3. Buscar palabra (ABB)");
        System.out.println("4. Reemplazar palabra");
        System.out.println("5. Deshacer (UNDO)");
        System.out.println("6. Rehacer (REDO)");
        System.out.println("7. Guardar archivo");
        System.out.println("8. Abrir archivo");
        System.out.println("0. Salir");
        System.out.println("============================================");
        System.out.print("Seleccione una opción: ");
    }
    
    private void limpiarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }


    private void ejecutar() {
        int opcion;

        do {
        	limpiarPantalla();
            mostrarMenu();

            while (!sc.hasNextInt()) {
                System.out.println("Ingrese un número válido.");
                sc.next();
            }

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1:
                    insertarTexto();
                    break;

                case 2:
                    editor.mostrarTexto();
                    break;

                case 3:
                    buscarPalabra();
                    break;

                case 4:
                    reemplazarPalabra();
                    break;

                case 5:
                    deshacer();
                    break;

                case 6:
                    rehacer();
                    break;

                case 7:
                    guardarArchivo();
                    break;

                case 8:
                    abrirArchivo();
                    break;

                case 0:
                    System.out.println("Saliendo del editor...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    private void insertarTexto() {
        System.out.println("Ingrese el texto:");
        String nuevo = sc.nextLine();

        historial.guardarEstado(editor.getContenido());
        editor.insertarTexto(nuevo);

        System.out.println("Texto agregado correctamente.");
    }

    private void buscarPalabra() {
        System.out.println("Ingrese palabra a buscar:");
        String palabra = sc.nextLine();

        Integer pos = editor.buscarPalabra(palabra);

        if (pos != null) {
            System.out.println("Palabra encontrada en posición: " + pos);
            System.out.println("Contexto: " + editor.obtenerContexto(pos, palabra.length()));
        } else {
            System.out.println("No se encontró la palabra.");
        }
    }

    private void reemplazarPalabra() {
        System.out.println("Ingrese palabra a reemplazar:");
        String buscar = sc.nextLine();

        System.out.println("Ingrese nueva palabra:");
        String reemplazo = sc.nextLine();

        if (!editor.getContenido().contains(buscar)) {
            System.out.println("La palabra no existe en el texto.");
            return;
        }

        historial.guardarEstado(editor.getContenido());
        editor.reemplazarPalabra(buscar, reemplazo);

        System.out.println("Reemplazo realizado.");
    }

    private void deshacer() {
        if (historial.hayUndo()) {
            editor.setContenido(historial.undo(editor.getContenido()));
            System.out.println("Se deshizo la última acción.");
        } else {
            System.out.println("No hay acciones para deshacer.");
        }
    }

    private void rehacer() {
        if (historial.hayRedo()) {
            editor.setContenido(historial.redo(editor.getContenido()));
            System.out.println("Se rehizo la última acción.");
        } else {
            System.out.println("No hay acciones para rehacer.");
        }
    }

    private void guardarArchivo() {
        System.out.println("Ingrese nombre del archivo (ejemplo: documento.txt):");
        String nombre = sc.nextLine();

        try {
            archivos.guardarArchivo(nombre, editor.getContenido());
            System.out.println("Archivo guardado correctamente.");
        } catch (Exception e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
        }
    }

    private void abrirArchivo() {
        System.out.println("Ingrese nombre del archivo a abrir:");
        String nombre = sc.nextLine();

        try {
            historial.guardarEstado(editor.getContenido());
            String contenido = archivos.abrirArchivo(nombre);
            editor.setContenido(contenido);
            System.out.println("Archivo cargado correctamente.");
        } catch (Exception e) {
            System.out.println("Error al abrir archivo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        MenuConsola app = new MenuConsola();
        app.ejecutar();
    }
}
