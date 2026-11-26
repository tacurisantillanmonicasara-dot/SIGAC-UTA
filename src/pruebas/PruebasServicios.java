package pruebas;

import modelo.Estudiante;
import modelo.Operacion;
import modelo.ResultadoComparacion;
import servicios.AlmacenEstudiantes;
import servicios.AlmacenLista;
import servicios.AlmacenVector;
import servicios.Formato;
import servicios.GestorEstudiantes;
import servicios.ServicioAtencion;

public class PruebasServicios {

    private static final String SW = GestorEstudiantes.CARRERA_SOFTWARE;

    public void ejecutar(Verificador v) {
        gestor(v, "lista", new AlmacenLista());
        gestor(v, "vector", new AlmacenVector());
        atencion(v);
        historial(v);
    }

    private GestorEstudiantes cargar(AlmacenEstudiantes almacen) {
        GestorEstudiantes gestor = new GestorEstudiantes(almacen, GestorEstudiantes.crearJerarquiaBase());
        int[] datos = {50, 30, 70, 20, 40, 60, 80};
        for (int m : datos) {
            gestor.registrar(new Estudiante(m, "Estudiante " + m, SW));
        }
        return gestor;
    }

    private void gestor(Verificador v, String tipo, AlmacenEstudiantes almacen) {
        String p = "[" + tipo + "] ";
        GestorEstudiantes gestor = cargar(almacen);
        v.afirmarIgual(p + "[NORMAL] Registro de siete estudiantes", 7, gestor.cantidadEstudiantes());
        v.afirmarIgual(p + "[NORMAL] Listado conserva el orden de registro", "50, 30, 70, 20, 40, 60, 80", Formato.matriculas(gestor.listar()));
        v.afirmar(p + "[NORMAL] Busqueda ABB encuentra la matricula 40", gestor.buscar(40) != null);
        v.afirmar(p + "[NORMAL] Busqueda secuencial encuentra la matricula 40", gestor.buscarSecuencial(40) != null);
        ResultadoComparacion comparacion = gestor.compararBusquedas(80);
        v.afirmarIgual(p + "[NORMAL] Secuencial usa 7 comparaciones para la matricula 80", 7, comparacion.getComparacionesSecuencial());
        v.afirmarIgual(p + "[NORMAL] ABB usa 3 comparaciones para la matricula 80", 3, comparacion.getComparacionesAbb());
        v.afirmar(p + "[NORMAL] Estudiante aparece en la jerarquia", gestor.getJerarquia().existe("40 - Estudiante 40"));
        v.afirmarExcepcion(p + "[ERROR] Rechaza matricula duplicada", IllegalArgumentException.class, () -> gestor.registrar(new Estudiante(50, "Otro", SW)));
        v.afirmarIgual(p + "[ERROR] El rechazo no altera el total", 7, gestor.cantidadEstudiantes());
        v.afirmarExcepcion(p + "[ERROR] Rechaza estudiante nulo", IllegalArgumentException.class, () -> gestor.registrar(null));
        v.afirmarExcepcion(p + "[ERROR] Rechaza carrera inexistente", IllegalArgumentException.class, () -> gestor.registrar(new Estudiante(90, "Nuevo", "Carrera falsa")));
        v.afirmarExcepcion(p + "[ERROR] Rechaza matricula no positiva", IllegalArgumentException.class, () -> new Estudiante(0, "Nuevo", SW));
        v.afirmarExcepcion(p + "[ERROR] Rechaza nombre vacio", IllegalArgumentException.class, () -> new Estudiante(91, "  ", SW));
        v.afirmarExcepcion(p + "[ERROR] Eliminar matricula inexistente", IllegalArgumentException.class, () -> gestor.eliminar(999));
        v.afirmarExcepcion(p + "[ERROR] Actualizar matricula inexistente", IllegalArgumentException.class, () -> gestor.actualizar(999, "X", SW));
        v.afirmar(p + "[EXTREMO] Buscar matricula inexistente devuelve nulo", gestor.buscar(999) == null);
        v.afirmar(p + "[EXTREMO] Comparacion de inexistente no la marca como encontrada", !gestor.compararBusquedas(999).isEncontrado());

        gestor.eliminar(30);
        v.afirmarIgual(p + "[NORMAL] Eliminar 30 conserva el inorden del ABB", "20, 40, 50, 60, 70, 80", Formato.matriculas(gestor.inorden()));
        v.afirmarIgual(p + "[NORMAL] Eliminar 30 lo quita del almacen", "50, 70, 20, 40, 60, 80", Formato.matriculas(gestor.listar()));
        v.afirmar(p + "[NORMAL] Eliminar 30 lo quita de la jerarquia", !gestor.getJerarquia().existe("30 - Estudiante 30"));
        gestor.actualizar(60, "Nombre Nuevo", "Telecomunicaciones");
        v.afirmar(p + "[NORMAL] Actualizar mueve al estudiante de carrera en la jerarquia", gestor.getJerarquia().existe("60 - Nombre Nuevo")
                && gestor.getJerarquia().hijosDe("Telecomunicaciones").contiene("60 - Nombre Nuevo"));

        GestorEstudiantes vacio = new GestorEstudiantes(new AlmacenLista(), GestorEstudiantes.crearJerarquiaBase());
        v.afirmarExcepcion(p + "[ERROR] Eliminar con estructura vacia", IllegalStateException.class, () -> vacio.eliminar(1));
        v.afirmar(p + "[EXTREMO] Buscar en estructura vacia devuelve nulo", vacio.buscar(1) == null);
        v.afirmarExcepcion(p + "[ERROR] Gestor rechaza almacen nulo", IllegalArgumentException.class, () -> new GestorEstudiantes(null, GestorEstudiantes.crearJerarquiaBase()));
    }

    private void atencion(Verificador v) {
        GestorEstudiantes gestor = cargar(new AlmacenLista());
        ServicioAtencion servicio = new ServicioAtencion(gestor);
        servicio.registrar(50, "Solicitud A");
        servicio.registrar(20, "Solicitud B");
        servicio.registrar(70, "Solicitud C");
        v.afirmarIgual("[NORMAL] Cola de atencion acumula tres solicitudes", 3, servicio.cantidadPendientes());
        v.afirmarIgual("[NORMAL] Atencion FIFO: primera solicitud", "Solicitud A", servicio.atenderSiguiente().getDescripcion());
        v.afirmarIgual("[NORMAL] Atencion FIFO: segunda solicitud", "Solicitud B", servicio.atenderSiguiente().getDescripcion());
        v.afirmarIgual("[NORMAL] Atencion FIFO: tercera solicitud", "Solicitud C", servicio.atenderSiguiente().getDescripcion());
        v.afirmarExcepcion("[ERROR] Atender con cola vacia", IllegalStateException.class, servicio::atenderSiguiente);
        v.afirmarExcepcion("[ERROR] Solicitud de matricula inexistente", IllegalArgumentException.class, () -> servicio.registrar(999, "X"));
        v.afirmarExcepcion("[ERROR] Solicitud sin descripcion", IllegalArgumentException.class, () -> servicio.registrar(50, " "));
        v.afirmarIgual("[NORMAL] Los ids de solicitud siguen incrementando", 4, servicio.registrar(50, "Solicitud D").getId());
    }

    private void historial(Verificador v) {
        GestorEstudiantes gestor = new GestorEstudiantes(new AlmacenLista(), GestorEstudiantes.crearJerarquiaBase());
        v.afirmarExcepcion("[ERROR] Deshacer con historial vacio", IllegalStateException.class, gestor::deshacer);
        gestor.registrar(new Estudiante(10, "Uno", SW));
        gestor.registrar(new Estudiante(20, "Dos", SW));
        Operacion ultima = gestor.deshacer();
        v.afirmarIgual("[NORMAL] Deshacer revierte primero el ultimo registro (LIFO)", 20, ultima.getEstudiante().getMatricula());
        v.afirmar("[NORMAL] Deshacer registro elimina de ABB y jerarquia", gestor.buscar(20) == null && !gestor.getJerarquia().existe("20 - Dos"));
        gestor.eliminar(10);
        gestor.deshacer();
        v.afirmar("[NORMAL] Deshacer eliminacion restaura al estudiante", gestor.buscar(10) != null && gestor.getJerarquia().existe("10 - Uno"));
        gestor.actualizar(10, "Uno Modificado", SW);
        gestor.deshacer();
        v.afirmarIgual("[NORMAL] Deshacer actualizacion restaura el nombre", "Uno", gestor.buscar(10).getNombre());
        gestor.deshacer();
        v.afirmarIgual("[EXTREMO] Deshacer todo deja el sistema vacio", 0, gestor.cantidadEstudiantes());
        v.afirmarExcepcion("[ERROR] Historial agotado lanza excepcion", IllegalStateException.class, gestor::deshacer);
    }
}
