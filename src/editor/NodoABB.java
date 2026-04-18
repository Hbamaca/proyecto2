package editor;

public class NodoABB {
    String palabra;
    int posicion;
    NodoABB izquierda;
    NodoABB derecha;

    public NodoABB(String palabra, int posicion) {
        this.palabra = palabra;
        this.posicion = posicion;
        this.izquierda = null;
        this.derecha = null;
    }
}