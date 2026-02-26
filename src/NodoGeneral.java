public class NodoGeneral<T> {

    private T dato;
    private LinkedList<NodoGeneral<T>> hijos;

    public NodoGeneral(T dato) {
        this.dato = dato;
        hijos = new LinkedList<>();
    }

    public T getDato() {
        return dato;
    }

    public LinkedList<NodoGeneral<T>> getHijos() {
        return hijos;
    }

    public void agregarHijo(NodoGeneral<T> hijo) {
        hijos.add(hijo);
    }
}



