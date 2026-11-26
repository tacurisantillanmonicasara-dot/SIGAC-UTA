package estructuras;

public class Pila<T> {

    private static class Nodo<E> {
        private final E dato;
        private final Nodo<E> abajo;

        private Nodo(E dato, Nodo<E> abajo) {
            this.dato = dato;
            this.abajo = abajo;
        }
    }

    private Nodo<T> cima;
    private int tamano;

    public void apilar(T dato) {
        if (dato == null) {
            throw new IllegalArgumentException("El dato no puede ser nulo");
        }
        cima = new Nodo<>(dato, cima);
        tamano++;
    }

    public T desapilar() {
        if (cima == null) {
            throw new IllegalStateException("La pila esta vacia");
        }
        T dato = cima.dato;
        cima = cima.abajo;
        tamano--;
        return dato;
    }

    public T verCima() {
        if (cima == null) {
            throw new IllegalStateException("La pila esta vacia");
        }
        return cima.dato;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

    public int tamano() {
        return tamano;
    }
}
