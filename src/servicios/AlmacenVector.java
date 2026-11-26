package servicios;

import estructuras.ListaEnlazada;
import estructuras.VectorDinamico;
import modelo.Estudiante;

public class AlmacenVector implements AlmacenEstudiantes {

    private final VectorDinamico<Estudiante> vector = new VectorDinamico<>();
    private int comparaciones;

    @Override
    public void agregar(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }
        if (buscarPorMatricula(estudiante.getMatricula()) != null) {
            throw new IllegalArgumentException("Matricula duplicada: " + estudiante.getMatricula());
        }
        vector.agregar(estudiante);
    }

    @Override
    public Estudiante buscarPorMatricula(int matricula) {
        comparaciones = 0;
        for (int i = 0; i < vector.tamano(); i++) {
            comparaciones++;
            if (vector.obtener(i).getMatricula() == matricula) {
                return vector.obtener(i);
            }
        }
        return null;
    }

    @Override
    public boolean eliminar(int matricula) {
        for (int i = 0; i < vector.tamano(); i++) {
            if (vector.obtener(i).getMatricula() == matricula) {
                vector.eliminarEn(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }
        int indice = vector.indiceDe(estudiante);
        if (indice < 0) {
            throw new IllegalArgumentException("Matricula inexistente: " + estudiante.getMatricula());
        }
        vector.establecer(indice, estudiante);
    }

    @Override
    public ListaEnlazada<Estudiante> listar() {
        ListaEnlazada<Estudiante> copia = new ListaEnlazada<>();
        for (Estudiante e : vector) {
            copia.agregarFinal(e);
        }
        return copia;
    }

    @Override
    public int tamano() {
        return vector.tamano();
    }

    @Override
    public int ultimasComparaciones() {
        return comparaciones;
    }
}
