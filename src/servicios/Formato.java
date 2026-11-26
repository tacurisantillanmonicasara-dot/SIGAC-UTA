package servicios;

import estructuras.ListaEnlazada;
import modelo.Estudiante;

public final class Formato {

    private Formato() {
    }

    public static String lista(ListaEnlazada<?> lista) {
        StringBuilder sb = new StringBuilder();
        boolean primero = true;
        for (Object elemento : lista) {
            if (!primero) {
                sb.append(", ");
            }
            sb.append(elemento);
            primero = false;
        }
        return sb.toString();
    }

    public static String matriculas(ListaEnlazada<Estudiante> lista) {
        StringBuilder sb = new StringBuilder();
        boolean primero = true;
        for (Estudiante e : lista) {
            if (!primero) {
                sb.append(", ");
            }
            sb.append(e.getMatricula());
            primero = false;
        }
        return sb.toString();
    }
}
