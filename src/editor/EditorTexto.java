package editor;

public class EditorTexto {

    private String contenido;

    public EditorTexto() {
        contenido = "";
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public void insertarTexto(String textoNuevo) {
        contenido += textoNuevo + "\n";
    }

    public void mostrarTexto() {
        System.out.println("========== CONTENIDO ==========");
        System.out.println(contenido);
        System.out.println("===============================");
    }

    public void reemplazarPalabra(String buscar, String reemplazo) {
    	contenido = contenido.replaceAll("\\b" + buscar + "\\b", reemplazo);
    }

    public ArbolABB construirArbol() {
        ArbolABB arbol = new ArbolABB();

        String[] palabras = contenido.split("\\s+");
        int indice = 0;

        for (String p : palabras) {
            if (p.trim().isEmpty()) continue;

            int pos = contenido.indexOf(p, indice);
            if (pos != -1) {
                arbol.insertar(p.toLowerCase(), pos);
                indice = pos + p.length();
            }
        }

        return arbol;
    }

    public Integer buscarPalabra(String palabra) {
        ArbolABB arbol = construirArbol();
        return arbol.buscar(palabra.toLowerCase());
    }

    public String obtenerContexto(int pos, int longitud) {
        int inicio = Math.max(0, pos - 10);
        int fin = Math.min(contenido.length(), pos + longitud + 10);
        return contenido.substring(inicio, fin);
    }
}