package pruebas;

import estructuras.ArbolBinarioBusqueda;
import estructuras.ArbolGeneral;
import estructuras.Cola;
import estructuras.ListaEnlazada;
import estructuras.Pila;
import estructuras.VectorDinamico;
import modelo.Estudiante;
import servicios.Formato;

public class PruebasEstructuras {

    private static Estudiante est(int matricula) {
        return new Estudiante(matricula, "Estudiante " + matricula, "Ingenieria en Software");
    }

    private static ArbolBinarioBusqueda arbolCaso() {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        int[] datos = {50, 30, 70, 20, 40, 60, 80};
        for (int m : datos) {
            arbol.insertar(est(m));
        }
        return arbol;
    }

    public void ejecutar(Verificador v) {
        listaEnlazada(v);
        vectorDinamico(v);
        pilaYCola(v);
        arbolBinario(v);
        arbolGeneral(v);
    }

    private void listaEnlazada(Verificador v) {
        ListaEnlazada<String> lista = new ListaEnlazada<>();
        v.afirmar("[EXTREMO] Lista nueva esta vacia", lista.estaVacia());
        lista.agregarFinal("a");
        lista.agregarFinal("b");
        lista.agregarInicio("z");
        v.afirmarIgual("[NORMAL] Lista conserva el orden de insercion", "z, a, b", Formato.lista(lista));
        v.afirmarIgual("[NORMAL] Lista obtiene por indice", "a", lista.obtener(1));
        v.afirmar("[NORMAL] Lista elimina el ultimo y sigue aceptando datos", lista.eliminar("b"));
        lista.agregarFinal("c");
        v.afirmarIgual("[NORMAL] Lista tras eliminar el ultimo y agregar", "z, a, c", Formato.lista(lista));
        v.afirmar("[EXTREMO] Lista no elimina un dato inexistente", !lista.eliminar("x"));
        v.afirmarIgual("[NORMAL] Lista elimina el primero", "z", lista.eliminarPrimero());
        v.afirmarExcepcion("[ERROR] Lista rechaza dato nulo", IllegalArgumentException.class, () -> lista.agregarFinal(null));
        v.afirmarExcepcion("[ERROR] Lista rechaza indice fuera de rango", IllegalArgumentException.class, () -> lista.obtener(10));
        ListaEnlazada<String> vacia = new ListaEnlazada<>();
        v.afirmarExcepcion("[ERROR] Lista vacia no permite eliminarPrimero", IllegalStateException.class, vacia::eliminarPrimero);
    }

    private void vectorDinamico(Verificador v) {
        VectorDinamico<Integer> vector = new VectorDinamico<>();
        for (int i = 0; i < 20; i++) {
            vector.agregar(i);
        }
        v.afirmarIgual("[EXTREMO] Vector crece mas alla de la capacidad inicial", 20, vector.tamano());
        v.afirmarIgual("[NORMAL] Vector obtiene por indice", 7, vector.obtener(7));
        vector.eliminarEn(0);
        v.afirmarIgual("[NORMAL] Vector desplaza elementos al eliminar", 1, vector.obtener(0));
        v.afirmarIgual("[NORMAL] Vector busca indice de un valor", 4, vector.indiceDe(5));
        v.afirmarExcepcion("[ERROR] Vector rechaza indice invalido", IllegalArgumentException.class, () -> vector.obtener(99));
        v.afirmarExcepcion("[ERROR] Vector rechaza nulo", IllegalArgumentException.class, () -> vector.agregar(null));
    }

    private void pilaYCola(Verificador v) {
        Pila<Integer> pila = new Pila<>();
        pila.apilar(1);
        pila.apilar(2);
        pila.apilar(3);
        v.afirmarIgual("[NORMAL] Pila devuelve en orden LIFO", 3, pila.desapilar());
        v.afirmarIgual("[NORMAL] Pila verCima no extrae", 2, pila.verCima());
        pila.desapilar();
        pila.desapilar();
        v.afirmar("[EXTREMO] Pila queda vacia tras extraer todo", pila.estaVacia());
        v.afirmarExcepcion("[ERROR] Pila vacia lanza excepcion al desapilar", IllegalStateException.class, pila::desapilar);

        Cola<String> cola = new Cola<>();
        cola.encolar("a");
        cola.encolar("b");
        cola.encolar("c");
        v.afirmarIgual("[NORMAL] Cola devuelve en orden FIFO", "a", cola.desencolar());
        v.afirmarIgual("[NORMAL] Cola verFrente no extrae", "b", cola.verFrente());
        cola.desencolar();
        cola.desencolar();
        cola.encolar("d");
        v.afirmarIgual("[EXTREMO] Cola reutilizable tras vaciarse", "d", cola.desencolar());
        v.afirmarExcepcion("[ERROR] Cola vacia lanza excepcion al desencolar", IllegalStateException.class, cola::desencolar);
        v.afirmarExcepcion("[ERROR] Cola rechaza nulo", IllegalArgumentException.class, () -> cola.encolar(null));
    }

    private void arbolBinario(Verificador v) {
        ArbolBinarioBusqueda arbol = arbolCaso();
        v.afirmarIgual("[NORMAL] ABB inorden del caso", "20, 30, 40, 50, 60, 70, 80", Formato.matriculas(arbol.inorden()));
        v.afirmarIgual("[NORMAL] ABB preorden del caso", "50, 30, 20, 40, 70, 60, 80", Formato.matriculas(arbol.preorden()));
        v.afirmarIgual("[NORMAL] ABB posorden del caso", "20, 40, 30, 60, 80, 70, 50", Formato.matriculas(arbol.posorden()));
        v.afirmarIgual("[NORMAL] ABB altura del caso", 2, arbol.altura());
        v.afirmar("[NORMAL] ABB busca una matricula existente", arbol.buscar(60) != null);
        arbol.buscar(80);
        v.afirmarIgual("[NORMAL] ABB cuenta 3 comparaciones en la busqueda de 80", 3, arbol.ultimasComparaciones());
        v.afirmar("[EXTREMO] ABB devuelve nulo para matricula inexistente", arbol.buscar(99) == null);
        v.afirmarIgual("[NORMAL] ABB minimo", 20, arbol.minimo().getMatricula());
        v.afirmarIgual("[NORMAL] ABB maximo", 80, arbol.maximo().getMatricula());
        v.afirmarExcepcion("[ERROR] ABB rechaza matricula duplicada", IllegalArgumentException.class, () -> arbol.insertar(est(50)));
        v.afirmarExcepcion("[ERROR] ABB rechaza estudiante nulo", IllegalArgumentException.class, () -> arbol.insertar(null));

        arbol.eliminar(30);
        v.afirmarIgual("[NORMAL] ABB inorden tras eliminar 30 (dos hijos)", "20, 40, 50, 60, 70, 80", Formato.matriculas(arbol.inorden()));
        v.afirmarIgual("[NORMAL] ABB preorden tras eliminar 30 usa el sucesor 40", "50, 40, 20, 70, 60, 80", Formato.matriculas(arbol.preorden()));
        arbol.eliminar(20);
        v.afirmarIgual("[NORMAL] ABB elimina una hoja", "40, 50, 60, 70, 80", Formato.matriculas(arbol.inorden()));
        arbol.eliminar(50);
        v.afirmarIgual("[NORMAL] ABB elimina la raiz con dos hijos", "40, 60, 70, 80", Formato.matriculas(arbol.inorden()));
        v.afirmar("[EXTREMO] ABB elimina inexistente sin cambiar tamano", !arbol.eliminar(999) && arbol.tamano() == 4);

        ArbolBinarioBusqueda unico = new ArbolBinarioBusqueda();
        unico.insertar(est(5));
        unico.eliminar(5);
        v.afirmar("[EXTREMO] ABB queda vacio al eliminar el unico nodo", unico.estaVacio());
        v.afirmarExcepcion("[ERROR] ABB vacio lanza excepcion al eliminar", IllegalStateException.class, () -> unico.eliminar(5));
        v.afirmarExcepcion("[ERROR] ABB vacio lanza excepcion en minimo", IllegalStateException.class, unico::minimo);

        ArbolBinarioBusqueda cadena = new ArbolBinarioBusqueda();
        for (int i = 1; i <= 5; i++) {
            cadena.insertar(est(i));
        }
        v.afirmarIgual("[EXTREMO] ABB degenerado tiene altura n-1", 4, cadena.altura());
    }

    private void arbolGeneral(Verificador v) {
        ArbolGeneral arbol = new ArbolGeneral("Universidad");
        arbol.agregarHijo("Universidad", "Facultad A");
        arbol.agregarHijo("Facultad A", "Carrera 1");
        arbol.agregarHijo("Carrera 1", "Est 1");
        arbol.agregarHijo("Carrera 1", "Est 2");
        arbol.agregarHijo("Facultad A", "Carrera 2");
        v.afirmarIgual("[NORMAL] Arbol general preorden", "Universidad, Facultad A, Carrera 1, Est 1, Est 2, Carrera 2", Formato.lista(arbol.preorden()));
        v.afirmarIgual("[NORMAL] Arbol general posorden", "Est 1, Est 2, Carrera 1, Carrera 2, Facultad A, Universidad", Formato.lista(arbol.posorden()));
        v.afirmarIgual("[NORMAL] Arbol general por niveles usa cola", "Universidad, Facultad A, Carrera 1, Carrera 2, Est 1, Est 2", Formato.lista(arbol.porNiveles()));
        v.afirmarIgual("[NORMAL] Arbol general cuenta hojas", 3, arbol.contarHojas());
        v.afirmarIgual("[NORMAL] Arbol general altura", 3, arbol.altura());
        v.afirmarIgual("[NORMAL] Arbol general nivel de una carrera", 2, arbol.nivelDe("Carrera 1"));
        v.afirmarIgual("[EXTREMO] Arbol general nivel de nodo inexistente", -1, arbol.nivelDe("Nada"));
        v.afirmarExcepcion("[ERROR] Arbol general rechaza padre inexistente", IllegalArgumentException.class, () -> arbol.agregarHijo("Nada", "X"));
        v.afirmarExcepcion("[ERROR] Arbol general rechaza etiqueta duplicada", IllegalArgumentException.class, () -> arbol.agregarHijo("Facultad A", "Est 1"));
        v.afirmarExcepcion("[ERROR] Arbol general no elimina la raiz", IllegalArgumentException.class, () -> arbol.eliminar("Universidad"));
        v.afirmar("[NORMAL] Arbol general elimina un subarbol completo", arbol.eliminar("Carrera 1") && !arbol.existe("Est 2"));
        v.afirmar("[EXTREMO] Arbol general elimina inexistente devuelve falso", !arbol.eliminar("Nada"));
    }
}
