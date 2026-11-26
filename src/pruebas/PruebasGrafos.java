package pruebas;

import estructuras.Grafo;
import modelo.Recomendacion;
import servicios.Formato;
import servicios.ServicioRedLaboratorio;
import servicios.ServicioRedSocial;

public class PruebasGrafos {

    public void ejecutar(Verificador v) {
        grafoBasico(v);
        redLaboratorio(v);
        redSocial(v);
    }

    private void grafoBasico(Verificador v) {
        Grafo g = new Grafo(true);
        v.afirmarExcepcion("[ERROR] Grafo vacio lanza excepcion en BFS", IllegalStateException.class, () -> g.bfs("A"));
        g.agregarVertice("A");
        g.agregarVertice("B");
        g.agregarVertice("C");
        g.agregarArista("A", "B", 1);
        g.agregarArista("C", "B", 1);
        v.afirmarExcepcion("[ERROR] Grafo rechaza vertice duplicado", IllegalArgumentException.class, () -> g.agregarVertice("A"));
        v.afirmarExcepcion("[ERROR] Grafo rechaza arista duplicada", IllegalArgumentException.class, () -> g.agregarArista("A", "B", 3));
        v.afirmarExcepcion("[ERROR] Grafo rechaza vertice inexistente", IllegalArgumentException.class, () -> g.agregarArista("A", "Z", 1));
        v.afirmarExcepcion("[ERROR] Grafo rechaza lazo", IllegalArgumentException.class, () -> g.agregarArista("A", "A", 1));
        v.afirmarExcepcion("[ERROR] Grafo rechaza peso no positivo", IllegalArgumentException.class, () -> g.agregarArista("A", "C", 0));
        v.afirmarExcepcion("[ERROR] Grafo rechaza eliminar arista inexistente", IllegalArgumentException.class, () -> g.eliminarArista("B", "A"));
        v.afirmarIgual("[NORMAL] Grafo elimina aristas entrantes de un vertice", 2, g.eliminarAristasEntrantes("B"));
        v.afirmar("[NORMAL] Grafo ya no tiene la arista A -> B", !g.existeArista("A", "B"));
        g.agregarArista("A", "B", 1);
        g.eliminarVertice("B");
        v.afirmarIgual("[NORMAL] Grafo elimina vertice y sus aristas", 2, g.cantidadVertices());
        v.afirmarIgual("[EXTREMO] Grafo sin aristas tras eliminar vertice", 0, g.cantidadAristas());
        Grafo solo = new Grafo(false);
        solo.agregarVertice("X");
        v.afirmarIgual("[EXTREMO] Grafo de un vertice: BFS devuelve solo el origen", "X", Formato.lista(solo.bfs("X")));
        Grafo ciclo = new Grafo(false);
        ciclo.agregarVertice("A");
        ciclo.agregarVertice("B");
        ciclo.agregarVertice("C");
        ciclo.agregarArista("A", "B", 1);
        ciclo.agregarArista("B", "C", 1);
        ciclo.agregarArista("C", "A", 1);
        v.afirmarIgual("[EXTREMO] Grafo con ciclo no repite vertices en DFS", "A, B, C", Formato.lista(ciclo.dfs("A")));
        v.afirmarIgual("[NORMAL] Grafo no dirigido cuenta cada arista una vez", 3, ciclo.cantidadAristas());
    }

    private void redLaboratorio(Verificador v) {
        ServicioRedLaboratorio red = ServicioRedLaboratorio.cargarCasoIntegrador();
        v.afirmarIgual("[NORMAL] Red lab tiene seis equipos", 6, red.cantidadEquipos());
        v.afirmarIgual("[NORMAL] Red lab BFS desde PC1", "PC1, SW1, PC3, SRV1, PC2", Formato.lista(red.bfs("PC1")));
        v.afirmarIgual("[NORMAL] Red lab DFS desde PC1", "PC1, SW1, SRV1, PC2, PC3", Formato.lista(red.dfs("PC1")));
        v.afirmarIgual("[NORMAL] Red lab identifica PC4 como no alcanzable", "PC4", Formato.lista(red.noAlcanzables("PC1")));
        v.afirmar("[NORMAL] Red lab hay camino de PC1 a PC2", red.hayCamino("PC1", "PC2"));
        v.afirmar("[NORMAL] Red lab no hay camino de PC1 a PC4", !red.hayCamino("PC1", "PC4"));
        v.afirmar("[NORMAL] Red lab es dirigida: no hay camino de PC2 a PC1", !red.hayCamino("PC2", "PC1"));
        red.desconectar("SW1", "SRV1");
        v.afirmarIgual("[NORMAL] Red lab BFS tras eliminar SW1 -> SRV1", "PC1, SW1, PC3", Formato.lista(red.bfs("PC1")));
        v.afirmarIgual("[NORMAL] Red lab no alcanzables tras eliminar la arista", "SRV1, PC2, PC4", Formato.lista(red.noAlcanzables("PC1")));
        v.afirmarExcepcion("[ERROR] Red lab rechaza origen inexistente en BFS", IllegalArgumentException.class, () -> red.bfs("PC9"));
        v.afirmarExcepcion("[ERROR] Red lab rechaza equipo duplicado", IllegalArgumentException.class, () -> red.agregarEquipo("PC1"));
        v.afirmarIgual("[EXTREMO] Red lab desde equipo aislado solo se alcanza a si mismo", "PC4", Formato.lista(red.bfs("PC4")));
    }

    private void redSocial(Verificador v) {
        ServicioRedSocial red = ServicioRedSocial.cargarCasoIntegrador();
        v.afirmarIgual("[NORMAL] Red social: amigos de Ana", "Beto, Carla", Formato.lista(red.amigos("Ana")));
        v.afirmarIgual("[NORMAL] Red social: recomendaciones para Ana", "Diego (2 amigos en comun), Elena (1 amigo en comun)", Formato.lista(red.recomendar("Ana")));
        v.afirmar("[NORMAL] Red social excluye al usuario y a sus amigos directos",
                !Formato.lista(red.recomendar("Ana")).contains("Ana") && !Formato.lista(red.recomendar("Ana")).contains("Beto"));
        v.afirmarIgual("[NORMAL] Red social: recomendaciones para Diego", "Ana (2 amigos en comun), Elena (1 amigo en comun)", Formato.lista(red.recomendar("Diego")));
        v.afirmarIgual("[NORMAL] Red social: amistad es simetrica", "Ana, Diego", Formato.lista(red.amigos("Beto")));
        ServicioRedSocial aislada = new ServicioRedSocial();
        aislada.registrarUsuario("Solo");
        v.afirmar("[EXTREMO] Usuario sin amigos no tiene recomendaciones", aislada.recomendar("Solo").estaVacia());
        ServicioRedSocial empate = new ServicioRedSocial();
        String[] nombres = {"U", "A", "B", "Z", "M"};
        for (String n : nombres) {
            empate.registrarUsuario(n);
        }
        empate.agregarAmistad("U", "A");
        empate.agregarAmistad("A", "Z");
        empate.agregarAmistad("A", "M");
        empate.agregarAmistad("A", "B");
        v.afirmarIgual("[EXTREMO] Empates se ordenan alfabeticamente", "B (1 amigo en comun), M (1 amigo en comun), Z (1 amigo en comun)", Formato.lista(empate.recomendar("U")));
        v.afirmarExcepcion("[ERROR] Red social rechaza usuario inexistente", IllegalArgumentException.class, () -> red.recomendar("Nadie"));
        v.afirmarExcepcion("[ERROR] Red social rechaza amistad duplicada", IllegalArgumentException.class, () -> red.agregarAmistad("Beto", "Ana"));
        v.afirmarExcepcion("[ERROR] Red social rechaza amistad consigo mismo", IllegalArgumentException.class, () -> red.agregarAmistad("Ana", "Ana"));
        v.afirmarExcepcion("[ERROR] Red social rechaza nombre nulo", IllegalArgumentException.class, () -> red.registrarUsuario(null));
        red.eliminarAmistad("Carla", "Elena");
        Recomendacion[] restantes = new Recomendacion[1];
        for (Recomendacion r : red.recomendar("Ana")) {
            restantes[0] = r;
        }
        v.afirmarIgual("[NORMAL] Tras eliminar Carla-Elena solo queda Diego", "Diego", restantes[0].getNombre());
    }
}
