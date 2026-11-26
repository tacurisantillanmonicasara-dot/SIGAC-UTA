package servicios;

import estructuras.ListaEnlazada;
import modelo.Estudiante;

public interface AlmacenEstudiantes {

    void agregar(Estudiante estudiante);

    Estudiante buscarPorMatricula(int matricula);

    boolean eliminar(int matricula);

    void actualizar(Estudiante estudiante);

    ListaEnlazada<Estudiante> listar();

    int tamano();

    int ultimasComparaciones();
}
