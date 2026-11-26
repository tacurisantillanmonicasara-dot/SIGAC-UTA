package servicios;

import java.io.PrintStream;
import modelo.Estudiante;
import modelo.ResultadoComparacion;
import modelo.SolicitudLaboratorio;
import modelo.Operacion;
import modelo.Recomendacion;

public class CasoIntegrador {

    private static final int[] MATRICULAS = {50, 30, 70, 20, 40, 60, 80};
    private static final String[] NOMBRES = {
        "Luis Mora", "Maria Paredes", "Jorge Vera", "Sofia Lara", "Carlos Naranjo", "Daniela Ruiz", "Pablo Salazar"
    };

    private GestorEstudiantes gestor;
    private ServicioAtencion atencion;
    private ServicioRedLaboratorio laboratorio;
    private ServicioRedSocial social;

    public GestorEstudiantes getGestor() {
        return gestor;
    }

    public ServicioAtencion getAtencion() {
        return atencion;
    }

    public ServicioRedLaboratorio getLaboratorio() {
        return laboratorio;
    }

    public ServicioRedSocial getSocial() {
        return social;
    }

    public void ejecutar(PrintStream salida) {
        gestor = new GestorEstudiantes(new AlmacenLista(), GestorEstudiantes.crearJerarquiaBase());
        atencion = new ServicioAtencion(gestor);
        laboratorio = ServicioRedLaboratorio.cargarCasoIntegrador();
        social = ServicioRedSocial.cargarCasoIntegrador();

        salida.println("=== CASO INTEGRADOR SIGAC-UTA ===");
        salida.println();
        salida.println("--- M1 y M3: estudiantes, ABB y jerarquia ---");
        for (int i = 0; i < MATRICULAS.length; i++) {
            gestor.registrar(new Estudiante(MATRICULAS[i], NOMBRES[i], GestorEstudiantes.CARRERA_SOFTWARE));
        }
        salida.println("Orden de insercion: " + Formato.matriculas(gestor.listar()));
        salida.println("ABB inorden:   " + Formato.matriculas(gestor.inorden()));
        salida.println("ABB preorden:  " + Formato.matriculas(gestor.preorden()));
        salida.println("ABB posorden:  " + Formato.matriculas(gestor.posorden()));
        ResultadoComparacion comparacion = gestor.compararBusquedas(80);
        salida.println("Comparacion de busqueda: " + comparacion);
        salida.println();
        salida.println("Jerarquia academica:");
        salida.print(gestor.getJerarquia().imprimir());
        salida.println();

        gestor.eliminar(30);
        salida.println("Se elimino la matricula 30 (nodo con dos hijos, sucesor inorden)");
        salida.println("ABB inorden:   " + Formato.matriculas(gestor.inorden()));
        salida.println("ABB preorden:  " + Formato.matriculas(gestor.preorden()));
        gestor.actualizar(60, "Daniela Ruiz Mora", GestorEstudiantes.CARRERA_SOFTWARE);
        salida.println("Se actualizo el nombre de la matricula 60: " + gestor.buscar(60).getNombre());
        salida.println();

        salida.println("--- M2: cola FIFO y pila LIFO ---");
        atencion.registrar(50, "Reserva de laboratorio de redes");
        atencion.registrar(20, "Prestamo de equipo de medicion");
        atencion.registrar(70, "Acceso al servidor de practicas");
        salida.println("Solicitudes en cola: " + atencion.cantidadPendientes());
        for (int i = 0; i < 3; i++) {
            SolicitudLaboratorio atendida = atencion.atenderSiguiente();
            salida.println("Atendida (FIFO): " + atendida);
        }
        for (int i = 0; i < 2; i++) {
            Operacion deshecha = gestor.deshacer();
            salida.println("Deshecha (LIFO): " + deshecha);
        }
        salida.println("ABB inorden tras deshacer: " + Formato.matriculas(gestor.inorden()));
        salida.println("Nombre de la matricula 60 restaurado: " + gestor.buscar(60).getNombre());
        salida.println();

        salida.println("--- M4: red de laboratorios (grafo dirigido y ponderado) ---");
        salida.print(laboratorio.describir());
        salida.println("BFS desde PC1: " + Formato.lista(laboratorio.bfs("PC1")));
        salida.println("DFS desde PC1: " + Formato.lista(laboratorio.dfs("PC1")));
        salida.println("No alcanzables desde PC1: " + Formato.lista(laboratorio.noAlcanzables("PC1")));
        laboratorio.desconectar("SW1", "SRV1");
        salida.println("Se elimino la arista SW1 -> SRV1");
        salida.println("BFS desde PC1: " + Formato.lista(laboratorio.bfs("PC1")));
        salida.println("No alcanzables desde PC1: " + Formato.lista(laboratorio.noAlcanzables("PC1")));
        salida.println();

        salida.println("--- M5: recomendaciones de contactos ---");
        salida.println("Amigos de Ana: " + Formato.lista(social.amigos("Ana")));
        for (Recomendacion r : social.recomendar("Ana")) {
            salida.println("Recomendado a Ana: " + r);
        }
    }
}
