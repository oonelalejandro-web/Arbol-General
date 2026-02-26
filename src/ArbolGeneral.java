public class ArbolGeneral<T> {

    private NodoGeneral<T> raiz;

    public ArbolGeneral(T datoRaiz) {
        raiz = new NodoGeneral<>(datoRaiz);
    }

    public NodoGeneral<T> getRaiz() {
        return raiz;
    }

    public void recorrerPreorden(NodoGeneral<T> nodo) {
        if (nodo != null) {

            System.out.print(nodo.getDato() + " ");

            NodoLista<NodoGeneral<T>> actual =
                    nodo.getHijos().getCabeza();

            while (actual != null) {
                recorrerPreorden(actual.dato);
                actual = actual.siguiente;
            }
        }
    }
}

