package estructuras;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Cola<T> implements Iterable<T> {

    private static class Nodo<E> {
        private final E dato;
        private Nodo<E> siguiente;

        private Nodo(E dato) {
            this.dato = dato;
        }
    }

    private Nodo<T> frente;
    private Nodo<T> fondo;
    private int tamano;

    public void encolar(T dato) {
        if (dato == null) {
            throw new IllegalArgumentException("El dato no puede ser nulo");
        }
        Nodo<T> nuevo = new Nodo<>(dato);
        if (fondo == null) {
            frente = nuevo;
        } else {
            fondo.siguiente = nuevo;
        }
        fondo = nuevo;
        tamano++;
    }

    public T desencolar() {
        if (frente == null) {
            throw new IllegalStateException("La cola esta vacia");
        }
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) {
            fondo = null;
        }
        tamano--;
        return dato;
    }

    public T verFrente() {
        if (frente == null) {
            throw new IllegalStateException("La cola esta vacia");
        }
        return frente.dato;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

    public int tamano() {
        return tamano;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> actual = frente;

            @Override
            public boolean hasNext() {
                return actual != null;
            }

            @Override
            public T next() {
                if (actual == null) {
                    throw new NoSuchElementException();
                }
                T dato = actual.dato;
                actual = actual.siguiente;
                return dato;
            }
        };
    }
}
