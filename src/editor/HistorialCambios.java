package editor;

import java.util.Stack;

public class HistorialCambios {

    private Stack<String> undoStack;
    private Stack<String> redoStack;

    public HistorialCambios() {
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    public void guardarEstado(String textoActual) {
        undoStack.push(textoActual);
        redoStack.clear();
    }

    public String undo(String textoActual) {
        if (!undoStack.isEmpty()) {
            redoStack.push(textoActual);
            return undoStack.pop();
        }
        return textoActual;
    }

    public String redo(String textoActual) {
        if (!redoStack.isEmpty()) {
            undoStack.push(textoActual);
            return redoStack.pop();
        }
        return textoActual;
    }

    public boolean hayUndo() {
        return !undoStack.isEmpty();
    }

    public boolean hayRedo() {
        return !redoStack.isEmpty();
    }
}
