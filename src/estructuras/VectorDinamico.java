package estructuras;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class VectorDinamico<T> implements Iterable<T> {

    private static final int CAPACIDAD_INICIAL = 4;

    private Object[] datos;
    private int tamano;

    public VectorDinamico() {
        datos = new Object[CAPACIDAD_INICIAL];
    }

    public void agregar(T dato) {
        if (dato == null) {
            throw new IllegalArgumentException("El dato no puede ser nulo");
        }
        if (tamano == datos.length) {
            ampliar();
        }
        datos[tamano] = dato;
        tamano++;
    }

    @SuppressWarnings("unchecked")
    public T obtener(int indice) {
        validarIndice(indice);
        return (T) datos[indice];
    }

    public void establecer(int indice, T dato) {
        if (dato == null) {
            throw new IllegalArgumentException("El dato no puede ser nulo");
        }
        validarIndice(indice);
        datos[indice] = dato;
    }

    @SuppressWarnings("unchecked")
    public T eliminarEn(int indice) {
        validarIndice(indice);
        T eliminado = (T) datos[indice];
        for (int i = indice; i < tamano - 1; i++) {
            datos[i] = datos[i + 1];
        }
        datos[tamano - 1] = null;
        tamano--;
        return eliminado;
    }

    public int indiceDe(T dato) {
        if (dato == null) {
            return -1;
        }
        for (int i = 0; i < tamano; i++) {
            if (datos[i].equals(dato)) {
                return i;
            }
        }
        return -1;
    }

    public int tamano() {
        return tamano;
    }

    public boolean estaVacio() {
        return tamano == 0;
    }

    private void ampliar() {
        Object[] nuevo = new Object[datos.length * 2];
        for (int i = 0; i < tamano; i++) {
            nuevo[i] = datos[i];
        }
        datos = nuevo;
    }

    private void validarIndice(int indice) {
        if (indice < 0 || indice >= tamano) {
            throw new IllegalArgumentException("Indice fuera de rango: " + indice);
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int posicion = 0;

            @Override
            public boolean hasNext() {
                return posicion < tamano;
            }

            @Override
            @SuppressWarnings("unchecked")
            public T next() {
                if (posicion >= tamano) {
                    throw new NoSuchElementException();
                }
                T dato = (T) datos[posicion];
                posicion++;
                return dato;
            }
        };
    }
}
