// Clase Nodo: representa un elemento dentro de la pila
// Cada nodo guarda un dato y un puntero al nodo que está debajo de él
public class Nodo {

    String dato;       // El nombre del documento
    Nodo siguiente;    // Puntero al nodo de abajo en la pila

    // Constructor: crea un nodo con el dato y sin conexión
    public Nodo(String dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
