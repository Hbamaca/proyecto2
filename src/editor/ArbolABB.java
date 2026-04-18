package editor;

public class ArbolABB {

    private NodoABB raiz;

    public ArbolABB() {
        raiz = null;
    }

    public void insertar(String palabra, int posicion) {
        raiz = insertarRec(raiz, palabra, posicion);
    }

    private NodoABB insertarRec(NodoABB nodo, String palabra, int posicion) {
        if (nodo == null) {
            return new NodoABB(palabra, posicion);
        }

        if (palabra.compareTo(nodo.palabra) < 0) {
            nodo.izquierda = insertarRec(nodo.izquierda, palabra, posicion);
        } else if (palabra.compareTo(nodo.palabra) > 0) {
            nodo.derecha = insertarRec(nodo.derecha, palabra, posicion);
        }

        return nodo;
    }

    public Integer buscar(String palabra) {
        NodoABB actual = raiz;

        while (actual != null) {
            if (palabra.equals(actual.palabra)) {
                return actual.posicion;
            }

            if (palabra.compareTo(actual.palabra) < 0) {
                actual = actual.izquierda;
            } else {
                actual = actual.derecha;
            }
        }

        return null;
    }
}