package servicios;

import estructuras.Cola;
import modelo.SolicitudLaboratorio;

public class ServicioAtencion {

    private final GestorEstudiantes gestor;
    private final Cola<SolicitudLaboratorio> pendientes = new Cola<>();
    private int siguienteId = 1;

    public ServicioAtencion(GestorEstudiantes gestor) {
        if (gestor == null) {
            throw new IllegalArgumentException("El gestor de estudiantes no puede ser nulo");
        }
        this.gestor = gestor;
    }

    public SolicitudLaboratorio registrar(int matricula, String descripcion) {
        if (gestor.buscar(matricula) == null) {
            throw new IllegalArgumentException("Matricula inexistente: " + matricula);
        }
        SolicitudLaboratorio solicitud = new SolicitudLaboratorio(siguienteId, matricula, descripcion);
        pendientes.encolar(solicitud);
        siguienteId++;
        return solicitud;
    }

    public SolicitudLaboratorio atenderSiguiente() {
        if (pendientes.estaVacia()) {
            throw new IllegalStateException("No hay solicitudes pendientes");
        }
        return pendientes.desencolar();
    }

    public SolicitudLaboratorio verSiguiente() {
        if (pendientes.estaVacia()) {
            throw new IllegalStateException("No hay solicitudes pendientes");
        }
        return pendientes.verFrente();
    }

    public Cola<SolicitudLaboratorio> getPendientes() {
        return pendientes;
    }

    public int cantidadPendientes() {
        return pendientes.tamano();
    }
}
