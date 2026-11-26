package servicios;

import estructuras.Grafo;
import estructuras.ListaEnlazada;

public class ServicioRedLaboratorio {

    private final Grafo grafo = new Grafo(true);

    public static ServicioRedLaboratorio cargarCasoIntegrador() {
        ServicioRedLaboratorio red = new ServicioRedLaboratorio();
        red.agregarEquipo("PC1");
        red.agregarEquipo("SW1");
        red.agregarEquipo("SRV1");
        red.agregarEquipo("PC2");
        red.agregarEquipo("PC3");
        red.agregarEquipo("PC4");
        red.conectar("PC1", "SW1", 1);
        red.conectar("SW1", "SRV1", 2);
        red.conectar("SRV1", "PC2", 1);
        red.conectar("PC1", "PC3", 4);
        return red;
    }

    public void agregarEquipo(String nombre) {
        grafo.agregarVertice(nombre);
    }

    public void conectar(String origen, String destino, int peso) {
        grafo.agregarArista(origen, destino, peso);
    }

    public void desconectar(String origen, String destino) {
        grafo.eliminarArista(origen, destino);
    }

    public void eliminarEquipo(String nombre) {
        grafo.eliminarVertice(nombre);
    }

    public ListaEnlazada<String> bfs(String origen) {
        return grafo.bfs(origen);
    }

    public ListaEnlazada<String> dfs(String origen) {
        return grafo.dfs(origen);
    }

    public ListaEnlazada<String> noAlcanzables(String origen) {
        return grafo.noAlcanzables(origen);
    }

    public boolean hayCamino(String origen, String destino) {
        return grafo.hayCamino(origen, destino);
    }

    public ListaEnlazada<String> equipos() {
        return grafo.vertices();
    }

    public int cantidadEquipos() {
        return grafo.cantidadVertices();
    }

    public int cantidadConexiones() {
        return grafo.cantidadAristas();
    }

    public String describir() {
        return grafo.describir();
    }
}
