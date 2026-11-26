package servicios;

import estructuras.ArbolBinarioBusqueda;
import estructuras.ArbolGeneral;
import estructuras.ListaEnlazada;
import estructuras.Pila;
import modelo.Estudiante;
import modelo.Operacion;
import modelo.ResultadoComparacion;

public class GestorEstudiantes {

    public static final String UNIVERSIDAD = "Universidad Tecnica de Ambato";
    public static final String FACULTAD_BASE = "FISEI";
    public static final String CARRERA_SOFTWARE = "Ingenieria en Software";
    private static final int NIVEL_CARRERA = 2;
    private static final int NIVEL_FACULTAD = 1;

    private final AlmacenEstudiantes almacen;
    private final ArbolBinarioBusqueda indice = new ArbolBinarioBusqueda();
    private final ArbolGeneral jerarquia;
    private final Pila<Operacion> historial = new Pila<>();

    public GestorEstudiantes(AlmacenEstudiantes almacen, ArbolGeneral jerarquia) {
        if (almacen == null) {
            throw new IllegalArgumentException("El almacen no puede ser nulo");
        }
        if (jerarquia == null) {
            throw new IllegalArgumentException("La jerarquia no puede ser nula");
        }
        this.almacen = almacen;
        this.jerarquia = jerarquia;
    }

    public static ArbolGeneral crearJerarquiaBase() {
        ArbolGeneral arbol = new ArbolGeneral(UNIVERSIDAD);
        arbol.agregarHijo(UNIVERSIDAD, FACULTAD_BASE);
        arbol.agregarHijo(FACULTAD_BASE, CARRERA_SOFTWARE);
        arbol.agregarHijo(FACULTAD_BASE, "Tecnologias de la Informacion");
        arbol.agregarHijo(FACULTAD_BASE, "Telecomunicaciones");
        return arbol;
    }

    public void registrar(Estudiante estudiante) {
        registrarInterno(estudiante);
        historial.apilar(Operacion.registro(estudiante));
    }

    public Estudiante eliminar(int matricula) {
        if (almacen.tamano() == 0) {
            throw new IllegalStateException("No hay estudiantes registrados");
        }
        Estudiante eliminado = eliminarInterno(matricula);
        historial.apilar(Operacion.eliminacion(eliminado));
        return eliminado;
    }

    public Estudiante actualizar(int matricula, String nuevoNombre, String nuevaCarrera) {
        Estudiante anterior = almacen.buscarPorMatricula(matricula);
        if (anterior == null) {
            throw new IllegalArgumentException("Matricula inexistente: " + matricula);
        }
        Estudiante nuevo = new Estudiante(matricula, nuevoNombre, nuevaCarrera);
        actualizarInterno(nuevo);
        historial.apilar(Operacion.actualizacion(nuevo, anterior));
        return nuevo;
    }

    public Operacion deshacer() {
        if (historial.estaVacia()) {
            throw new IllegalStateException("No hay operaciones para deshacer");
        }
        Operacion operacion = historial.desapilar();
        switch (operacion.getTipo()) {
            case REGISTRAR -> eliminarInterno(operacion.getEstudiante().getMatricula());
            case ELIMINAR -> registrarInterno(operacion.getEstudiante());
            case ACTUALIZAR -> actualizarInterno(operacion.getAnterior());
        }
        return operacion;
    }

    public Estudiante buscar(int matricula) {
        return indice.buscar(matricula);
    }

    public Estudiante buscarSecuencial(int matricula) {
        return almacen.buscarPorMatricula(matricula);
    }

    public ResultadoComparacion compararBusquedas(int matricula) {
        Estudiante porLista = almacen.buscarPorMatricula(matricula);
        int comparacionesLista = almacen.ultimasComparaciones();
        Estudiante porArbol = indice.buscar(matricula);
        int comparacionesArbol = indice.ultimasComparaciones();
        return new ResultadoComparacion(matricula, porLista != null && porArbol != null, comparacionesLista, comparacionesArbol);
    }

    public ListaEnlazada<Estudiante> listar() {
        return almacen.listar();
    }

    public ListaEnlazada<Estudiante> preorden() {
        return indice.preorden();
    }

    public ListaEnlazada<Estudiante> inorden() {
        return indice.inorden();
    }

    public ListaEnlazada<Estudiante> posorden() {
        return indice.posorden();
    }

    public int cantidadEstudiantes() {
        return almacen.tamano();
    }

    public int alturaIndice() {
        return indice.altura();
    }

    public int operacionesPendientesDeDeshacer() {
        return historial.tamano();
    }

    public ArbolGeneral getJerarquia() {
        return jerarquia;
    }

    public void agregarFacultad(String facultad) {
        jerarquia.agregarHijo(UNIVERSIDAD, facultad);
    }

    public void agregarCarrera(String facultad, String carrera) {
        if (jerarquia.nivelDe(facultad) != NIVEL_FACULTAD) {
            throw new IllegalArgumentException("La facultad no existe: " + facultad);
        }
        jerarquia.agregarHijo(facultad, carrera);
    }

    private void registrarInterno(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }
        validarCarrera(estudiante.getCarrera());
        almacen.agregar(estudiante);
        indice.insertar(estudiante);
        jerarquia.agregarHijo(estudiante.getCarrera(), estudiante.etiqueta());
    }

    private Estudiante eliminarInterno(int matricula) {
        Estudiante existente = almacen.buscarPorMatricula(matricula);
        if (existente == null) {
            throw new IllegalArgumentException("Matricula inexistente: " + matricula);
        }
        almacen.eliminar(matricula);
        indice.eliminar(matricula);
        jerarquia.eliminar(existente.etiqueta());
        return existente;
    }

    private void actualizarInterno(Estudiante nuevo) {
        Estudiante actual = almacen.buscarPorMatricula(nuevo.getMatricula());
        if (actual == null) {
            throw new IllegalArgumentException("Matricula inexistente: " + nuevo.getMatricula());
        }
        validarCarrera(nuevo.getCarrera());
        jerarquia.eliminar(actual.etiqueta());
        jerarquia.agregarHijo(nuevo.getCarrera(), nuevo.etiqueta());
        almacen.actualizar(nuevo);
        indice.reemplazar(nuevo);
    }

    private void validarCarrera(String carrera) {
        if (jerarquia.nivelDe(carrera) != NIVEL_CARRERA) {
            throw new IllegalArgumentException("La carrera no existe en la jerarquia academica: " + carrera);
        }
    }
}
