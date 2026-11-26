package servicios;

import estructuras.ListaEnlazada;
import modelo.Estudiante;

public class AlmacenLista implements AlmacenEstudiantes {

    private final ListaEnlazada<Estudiante> lista = new ListaEnlazada<>();
    private int comparaciones;

    @Override
    public void agregar(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }
        if (buscarPorMatricula(estudiante.getMatricula()) != null) {
            throw new IllegalArgumentException("Matricula duplicada: " + estudiante.getMatricula());
        }
        lista.agregarFinal(estudiante);
    }

    @Override
    public Estudiante buscarPorMatricula(int matricula) {
        comparaciones = 0;
        for (Estudiante e : lista) {
            comparaciones++;
            if (e.getMatricula() == matricula) {
                return e;
            }
        }
        return null;
    }

    @Override
    public boolean eliminar(int matricula) {
        Estudiante existente = buscarPorMatricula(matricula);
        if (existente == null) {
            return false;
        }
        return lista.eliminar(existente);
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }
        int indice = lista.indiceDe(estudiante);
        if (indice < 0) {
            throw new IllegalArgumentException("Matricula inexistente: " + estudiante.getMatricula());
        }
        lista.establecer(indice, estudiante);
    }

    @Override
    public ListaEnlazada<Estudiante> listar() {
        ListaEnlazada<Estudiante> copia = new ListaEnlazada<>();
        for (Estudiante e : lista) {
            copia.agregarFinal(e);
        }
        return copia;
    }

    @Override
    public int tamano() {
        return lista.tamano();
    }

    @Override
    public int ultimasComparaciones() {
        return comparaciones;
    }
}
