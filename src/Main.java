public class Main {

    public static void main(String[] args) {

        ArbolGeneral<String> arbol = new ArbolGeneral<>("A");

        NodoGeneral<String> nodoB = new NodoGeneral<>("B");
        NodoGeneral<String> nodoC = new NodoGeneral<>("C");
        NodoGeneral<String> nodoD = new NodoGeneral<>("D");
        NodoGeneral<String> nodoE = new NodoGeneral<>("E");

        arbol.getRaiz().agregarHijo(nodoB);
        arbol.getRaiz().agregarHijo(nodoC);

        nodoB.agregarHijo(nodoD);
        nodoB.agregarHijo(nodoE);

        System.out.println("Cantidad de hijos de la raíz: " +
                arbol.getRaiz().getHijos().size());

        System.out.println("Hijos de la raíz manualmente:");

        NodoLista<NodoGeneral<String>> actual =
                arbol.getRaiz().getHijos().getCabeza();

        while (actual != null) {
            System.out.println(actual.dato.getDato());
            actual = actual.siguiente;
        }

        System.out.println("Recorrido Preorden completo:");
        arbol.recorrerPreorden(arbol.getRaiz());
    }
}
