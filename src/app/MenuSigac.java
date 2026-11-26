package app;

import estructuras.ListaEnlazada;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.NoSuchElementException;
import java.util.Scanner;
import modelo.Estudiante;
import modelo.Operacion;
import modelo.Recomendacion;
import modelo.SolicitudLaboratorio;
import servicios.AlmacenLista;
import servicios.CasoIntegrador;
import servicios.Formato;
import servicios.GestorEstudiantes;
import servicios.ServicioAtencion;
import servicios.ServicioRedLaboratorio;
import servicios.ServicioRedSocial;

public class MenuSigac {

    private final Scanner scanner;
    private final PrintStream salida;
    private final GestorEstudiantes gestor;
    private final ServicioAtencion atencion;
    private ServicioRedLaboratorio laboratorio;
    private ServicioRedSocial social;

    public MenuSigac(InputStream entrada, PrintStream salida) {
        this.scanner = new Scanner(entrada);
        this.salida = salida;
        this.gestor = new GestorEstudiantes(new AlmacenLista(), GestorEstudiantes.crearJerarquiaBase());
        this.atencion = new ServicioAtencion(gestor);
        this.laboratorio = new ServicioRedLaboratorio();
        this.social = new ServicioRedSocial();
    }

    public void ejecutar() {
        try {
            boolean continuar = true;
            while (continuar) {
                salida.println();
                salida.println("===== SIGAC-UTA =====");
                salida.println("1. Gestion de estudiantes (M1, M3)");
                salida.println("2. Atencion de solicitudes de laboratorio (M2)");
                salida.println("3. Jerarquia academica (M3)");
                salida.println("4. Red de laboratorios (M4)");
                salida.println("5. Red social y recomendaciones (M5)");
                salida.println("6. Ejecutar el caso integrador completo");
                salida.println("0. Salir");
                int opcion = leerEntero("Opcion: ");
                switch (opcion) {
                    case 1 -> moduloEstudiantes();
                    case 2 -> moduloAtencion();
                    case 3 -> moduloJerarquia();
                    case 4 -> moduloLaboratorio();
                    case 5 -> moduloSocial();
                    case 6 -> new CasoIntegrador().ejecutar(salida);
                    case 0 -> continuar = false;
                    default -> salida.println("Opcion invalida");
                }
            }
            salida.println("Hasta pronto");
        } catch (NoSuchElementException e) {
            salida.println("Fin de la entrada. Cerrando el sistema.");
        }
    }

    private void moduloEstudiantes() {
        boolean volver = false;
        while (!volver) {
            salida.println();
            salida.println("--- Estudiantes ---");
            salida.println("1. Registrar estudiante");
            salida.println("2. Buscar por matricula (ABB)");
            salida.println("3. Comparar busqueda secuencial y ABB");
            salida.println("4. Actualizar estudiante");
            salida.println("5. Eliminar estudiante");
            salida.println("6. Listar en orden de registro");
            salida.println("7. Recorridos del ABB");
            salida.println("8. Deshacer ultima operacion");
            salida.println("0. Volver");
            int opcion = leerEntero("Opcion: ");
            try {
                switch (opcion) {
                    case 1 -> registrarEstudiante();
                    case 2 -> buscarEstudiante();
                    case 3 -> compararBusquedas();
                    case 4 -> actualizarEstudiante();
                    case 5 -> eliminarEstudiante();
                    case 6 -> listarEstudiantes();
                    case 7 -> recorridosAbb();
                    case 8 -> deshacerOperacion();
                    case 0 -> volver = true;
                    default -> salida.println("Opcion invalida");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                salida.println("Error: " + e.getMessage());
            }
        }
    }

    private void registrarEstudiante() {
        int matricula = leerEntero("Matricula: ");
        String nombre = leerTexto("Nombre: ");
        String carrera = leerTexto("Carrera (por defecto " + GestorEstudiantes.CARRERA_SOFTWARE + "): ");
        if (carrera.isBlank()) {
            carrera = GestorEstudiantes.CARRERA_SOFTWARE;
        }
        gestor.registrar(new Estudiante(matricula, nombre, carrera));
        salida.println("Estudiante registrado");
    }

    private void buscarEstudiante() {
        int matricula = leerEntero("Matricula a buscar: ");
        Estudiante encontrado = gestor.buscar(matricula);
        salida.println(encontrado == null ? "No existe la matricula " + matricula : encontrado.toString());
    }

    private void compararBusquedas() {
        int matricula = leerEntero("Matricula a buscar: ");
        salida.println(gestor.compararBusquedas(matricula));
    }

    private void actualizarEstudiante() {
        int matricula = leerEntero("Matricula a actualizar: ");
        String nombre = leerTexto("Nuevo nombre: ");
        String carrera = leerTexto("Nueva carrera: ");
        gestor.actualizar(matricula, nombre, carrera);
        salida.println("Estudiante actualizado");
    }

    private void eliminarEstudiante() {
        int matricula = leerEntero("Matricula a eliminar: ");
        Estudiante eliminado = gestor.eliminar(matricula);
        salida.println("Eliminado: " + eliminado);
    }

    private void listarEstudiantes() {
        ListaEnlazada<Estudiante> lista = gestor.listar();
        if (lista.estaVacia()) {
            salida.println("No hay estudiantes registrados");
            return;
        }
        for (Estudiante e : lista) {
            salida.println(e);
        }
    }

    private void recorridosAbb() {
        if (gestor.cantidadEstudiantes() == 0) {
            salida.println("El indice esta vacio");
            return;
        }
        salida.println("Preorden: " + Formato.matriculas(gestor.preorden()));
        salida.println("Inorden:  " + Formato.matriculas(gestor.inorden()));
        salida.println("Posorden: " + Formato.matriculas(gestor.posorden()));
        salida.println("Altura del ABB: " + gestor.alturaIndice());
    }

    private void deshacerOperacion() {
        Operacion operacion = gestor.deshacer();
        salida.println("Operacion deshecha: " + operacion);
    }

    private void moduloAtencion() {
        boolean volver = false;
        while (!volver) {
            salida.println();
            salida.println("--- Atencion de laboratorio ---");
            salida.println("1. Registrar solicitud");
            salida.println("2. Atender siguiente solicitud (FIFO)");
            salida.println("3. Ver solicitudes pendientes");
            salida.println("0. Volver");
            int opcion = leerEntero("Opcion: ");
            try {
                switch (opcion) {
                    case 1 -> {
                        int matricula = leerEntero("Matricula del solicitante: ");
                        String descripcion = leerTexto("Descripcion: ");
                        salida.println("Registrada: " + atencion.registrar(matricula, descripcion));
                    }
                    case 2 -> {
                        SolicitudLaboratorio atendida = atencion.atenderSiguiente();
                        salida.println("Atendida: " + atendida);
                    }
                    case 3 -> {
                        if (atencion.cantidadPendientes() == 0) {
                            salida.println("No hay solicitudes pendientes");
                        }
                        for (SolicitudLaboratorio s : atencion.getPendientes()) {
                            salida.println(s);
                        }
                    }
                    case 0 -> volver = true;
                    default -> salida.println("Opcion invalida");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                salida.println("Error: " + e.getMessage());
            }
        }
    }

    private void moduloJerarquia() {
        boolean volver = false;
        while (!volver) {
            salida.println();
            salida.println("--- Jerarquia academica ---");
            salida.println("1. Ver jerarquia");
            salida.println("2. Agregar facultad");
            salida.println("3. Agregar carrera");
            salida.println("4. Estadisticas del arbol");
            salida.println("0. Volver");
            int opcion = leerEntero("Opcion: ");
            try {
                switch (opcion) {
                    case 1 -> salida.print(gestor.getJerarquia().imprimir());
                    case 2 -> {
                        gestor.agregarFacultad(leerTexto("Nombre de la facultad: "));
                        salida.println("Facultad agregada");
                    }
                    case 3 -> {
                        String facultad = leerTexto("Facultad: ");
                        String carrera = leerTexto("Nombre de la carrera: ");
                        gestor.agregarCarrera(facultad, carrera);
                        salida.println("Carrera agregada");
                    }
                    case 4 -> {
                        salida.println("Nodos: " + gestor.getJerarquia().contarNodos());
                        salida.println("Hojas: " + gestor.getJerarquia().contarHojas());
                        salida.println("Altura: " + gestor.getJerarquia().altura());
                    }
                    case 0 -> volver = true;
                    default -> salida.println("Opcion invalida");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                salida.println("Error: " + e.getMessage());
            }
        }
    }

    private void moduloLaboratorio() {
        boolean volver = false;
        while (!volver) {
            salida.println();
            salida.println("--- Red de laboratorios (grafo dirigido) ---");
            salida.println("1. Ver red");
            salida.println("2. Agregar equipo");
            salida.println("3. Conectar equipos");
            salida.println("4. Eliminar conexion");
            salida.println("5. BFS");
            salida.println("6. DFS");
            salida.println("7. Equipos no alcanzables");
            salida.println("8. Cargar red del caso integrador");
            salida.println("0. Volver");
            int opcion = leerEntero("Opcion: ");
            try {
                switch (opcion) {
                    case 1 -> salida.print(laboratorio.cantidadEquipos() == 0 ? "La red esta vacia\n" : laboratorio.describir());
                    case 2 -> {
                        laboratorio.agregarEquipo(leerTexto("Nombre del equipo: "));
                        salida.println("Equipo agregado");
                    }
                    case 3 -> {
                        String origen = leerTexto("Origen: ");
                        String destino = leerTexto("Destino: ");
                        int peso = leerEntero("Peso: ");
                        laboratorio.conectar(origen, destino, peso);
                        salida.println("Conexion creada");
                    }
                    case 4 -> {
                        String origen = leerTexto("Origen: ");
                        String destino = leerTexto("Destino: ");
                        laboratorio.desconectar(origen, destino);
                        salida.println("Conexion eliminada");
                    }
                    case 5 -> salida.println("BFS: " + Formato.lista(laboratorio.bfs(leerTexto("Equipo de origen: "))));
                    case 6 -> salida.println("DFS: " + Formato.lista(laboratorio.dfs(leerTexto("Equipo de origen: "))));
                    case 7 -> {
                        ListaEnlazada<String> aislados = laboratorio.noAlcanzables(leerTexto("Equipo de origen: "));
                        salida.println(aislados.estaVacia() ? "Todos los equipos son alcanzables" : "No alcanzables: " + Formato.lista(aislados));
                    }
                    case 8 -> {
                        laboratorio = ServicioRedLaboratorio.cargarCasoIntegrador();
                        salida.println("Red del caso integrador cargada");
                    }
                    case 0 -> volver = true;
                    default -> salida.println("Opcion invalida");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                salida.println("Error: " + e.getMessage());
            }
        }
    }

    private void moduloSocial() {
        boolean volver = false;
        while (!volver) {
            salida.println();
            salida.println("--- Red social ---");
            salida.println("1. Registrar usuario");
            salida.println("2. Agregar amistad");
            salida.println("3. Eliminar amistad");
            salida.println("4. Ver amigos de un usuario");
            salida.println("5. Recomendar contactos");
            salida.println("6. Cargar red del caso integrador");
            salida.println("0. Volver");
            int opcion = leerEntero("Opcion: ");
            try {
                switch (opcion) {
                    case 1 -> {
                        social.registrarUsuario(leerTexto("Nombre del usuario: "));
                        salida.println("Usuario registrado");
                    }
                    case 2 -> {
                        String a = leerTexto("Primer usuario: ");
                        String b = leerTexto("Segundo usuario: ");
                        social.agregarAmistad(a, b);
                        salida.println("Amistad registrada");
                    }
                    case 3 -> {
                        String a = leerTexto("Primer usuario: ");
                        String b = leerTexto("Segundo usuario: ");
                        social.eliminarAmistad(a, b);
                        salida.println("Amistad eliminada");
                    }
                    case 4 -> {
                        ListaEnlazada<String> amigos = social.amigos(leerTexto("Usuario: "));
                        salida.println(amigos.estaVacia() ? "Sin amigos registrados" : Formato.lista(amigos));
                    }
                    case 5 -> {
                        ListaEnlazada<Recomendacion> recomendados = social.recomendar(leerTexto("Usuario: "));
                        if (recomendados.estaVacia()) {
                            salida.println("No hay recomendaciones");
                        }
                        for (Recomendacion r : recomendados) {
                            salida.println(r);
                        }
                    }
                    case 6 -> {
                        social = ServicioRedSocial.cargarCasoIntegrador();
                        salida.println("Red social del caso integrador cargada");
                    }
                    case 0 -> volver = true;
                    default -> salida.println("Opcion invalida");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                salida.println("Error: " + e.getMessage());
            }
        }
    }

    private int leerEntero(String mensaje) {
        while (true) {
            salida.print(mensaje);
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                salida.println("Entrada invalida: se esperaba un numero entero");
            }
        }
    }

    private String leerTexto(String mensaje) {
        salida.print(mensaje);
        return scanner.nextLine().trim();
    }
}
