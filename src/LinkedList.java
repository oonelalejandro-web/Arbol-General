public class LinkedList<T> {

    private NodoLista<T> cabeza;
    private int tamaño;

    public LinkedList() {
        cabeza = null;
        tamaño = 0;
    }

    public void add(T elemento) {
        NodoLista<T> nuevo = new NodoLista<T>(elemento);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoLista<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }

        tamaño++;
    }

    public int size() {
        return tamaño;
    }

    public NodoLista<T> getCabeza() {
        return cabeza;
    }
}


