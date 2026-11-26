package estructuras;

import modelo.Estudiante;

public class ArbolBinarioBusqueda {

    private static class Nodo {
        private Estudiante dato;
        private Nodo izquierdo;
        private Nodo derecho;

        private Nodo(Estudiante dato) {
            this.dato = dato;
        }
    }

    private Nodo raiz;
    private int tamano;
    private int comparaciones;

    public void insertar(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }
        int clave = estudiante.getMatricula();
        Nodo padre = null;
        Nodo actual = raiz;
        while (actual != null) {
            padre = actual;
            int claveActual = actual.dato.getMatricula();
            if (clave == claveActual) {
                throw new IllegalArgumentException("Matricula duplicada: " + clave);
            }
            actual = clave < claveActual ? actual.izquierdo : actual.derecho;
        }
        Nodo nuevo = new Nodo(estudiante);
        if (padre == null) {
            raiz = nuevo;
        } else if (clave < padre.dato.getMatricula()) {
            padre.izquierdo = nuevo;
        } else {
            padre.derecho = nuevo;
        }
        tamano++;
    }

    public Estudiante buscar(int matricula) {
        comparaciones = 0;
        Nodo actual = raiz;
        while (actual != null) {
            comparaciones++;
            int claveActual = actual.dato.getMatricula();
            if (matricula == claveActual) {
                return actual.dato;
            }
            actual = matricula < claveActual ? actual.izquierdo : actual.derecho;
        }
        return null;
    }

    public boolean reemplazar(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }
        Nodo actual = raiz;
        while (actual != null) {
            int claveActual = actual.dato.getMatricula();
            if (estudiante.getMatricula() == claveActual) {
                actual.dato = estudiante;
                return true;
            }
            actual = estudiante.getMatricula() < claveActual ? actual.izquierdo : actual.derecho;
        }
        return false;
    }

    public boolean eliminar(int matricula) {
        if (raiz == null) {
            throw new IllegalStateException("El arbol esta vacio");
        }
        int antes = tamano;
        raiz = eliminar(raiz, matricula);
        return tamano < antes;
    }

    public Estudiante minimo() {
        if (raiz == null) {
            throw new IllegalStateException("El arbol esta vacio");
        }
        return minimo(raiz).dato;
    }

    public Estudiante maximo() {
        if (raiz == null) {
            throw new IllegalStateException("El arbol esta vacio");
        }
        Nodo actual = raiz;
        while (actual.derecho != null) {
            actual = actual.derecho;
        }
        return actual.dato;
    }

    public ListaEnlazada<Estudiante> preorden() {
        ListaEnlazada<Estudiante> resultado = new ListaEnlazada<>();
        preorden(raiz, resultado);
        return resultado;
    }

    public ListaEnlazada<Estudiante> inorden() {
        ListaEnlazada<Estudiante> resultado = new ListaEnlazada<>();
        inorden(raiz, resultado);
        return resultado;
    }

    public ListaEnlazada<Estudiante> posorden() {
        ListaEnlazada<Estudiante> resultado = new ListaEnlazada<>();
        posorden(raiz, resultado);
        return resultado;
    }

    public int altura() {
        return altura(raiz);
    }

    public int tamano() {
        return tamano;
    }

    public boolean estaVacio() {
        return tamano == 0;
    }

    public int ultimasComparaciones() {
        return comparaciones;
    }

    private Nodo eliminar(Nodo nodo, int matricula) {
        if (nodo == null) {
            return null;
        }
        int claveActual = nodo.dato.getMatricula();
        if (matricula < claveActual) {
            nodo.izquierdo = eliminar(nodo.izquierdo, matricula);
        } else if (matricula > claveActual) {
            nodo.derecho = eliminar(nodo.derecho, matricula);
        } else {
            tamano--;
            if (nodo.izquierdo == null) {
                return nodo.derecho;
            }
            if (nodo.derecho == null) {
                return nodo.izquierdo;
            }
            Nodo sucesor = minimo(nodo.derecho);
            nodo.dato = sucesor.dato;
            tamano++;
            nodo.derecho = eliminar(nodo.derecho, sucesor.dato.getMatricula());
        }
        return nodo;
    }

    private Nodo minimo(Nodo nodo) {
        Nodo actual = nodo;
        while (actual.izquierdo != null) {
            actual = actual.izquierdo;
        }
        return actual;
    }

    private void preorden(Nodo nodo, ListaEnlazada<Estudiante> resultado) {
        if (nodo == null) {
            return;
        }
        resultado.agregarFinal(nodo.dato);
        preorden(nodo.izquierdo, resultado);
        preorden(nodo.derecho, resultado);
    }

    private void inorden(Nodo nodo, ListaEnlazada<Estudiante> resultado) {
        if (nodo == null) {
            return;
        }
        inorden(nodo.izquierdo, resultado);
        resultado.agregarFinal(nodo.dato);
        inorden(nodo.derecho, resultado);
    }

    private void posorden(Nodo nodo, ListaEnlazada<Estudiante> resultado) {
        if (nodo == null) {
            return;
        }
        posorden(nodo.izquierdo, resultado);
        posorden(nodo.derecho, resultado);
        resultado.agregarFinal(nodo.dato);
    }

    private int altura(Nodo nodo) {
        if (nodo == null) {
            return -1;
        }
        int izquierda = altura(nodo.izquierdo);
        int derecha = altura(nodo.derecho);
        return 1 + (izquierda > derecha ? izquierda : derecha);
    }
}
