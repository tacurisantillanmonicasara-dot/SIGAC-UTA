package servicios;

import estructuras.Grafo;
import estructuras.ListaEnlazada;
import estructuras.VectorDinamico;
import modelo.Recomendacion;

public class ServicioRedSocial {

    private final Grafo grafo = new Grafo(false);

    public static ServicioRedSocial cargarCasoIntegrador() {
        ServicioRedSocial red = new ServicioRedSocial();
        red.registrarUsuario("Ana");
        red.registrarUsuario("Beto");
        red.registrarUsuario("Carla");
        red.registrarUsuario("Diego");
        red.registrarUsuario("Elena");
        red.agregarAmistad("Ana", "Beto");
        red.agregarAmistad("Ana", "Carla");
        red.agregarAmistad("Beto", "Diego");
        red.agregarAmistad("Carla", "Diego");
        red.agregarAmistad("Carla", "Elena");
        return red;
    }

    public void registrarUsuario(String nombre) {
        grafo.agregarVertice(nombre);
    }

    public void agregarAmistad(String usuarioA, String usuarioB) {
        grafo.agregarArista(usuarioA, usuarioB, 1);
    }

    public void eliminarAmistad(String usuarioA, String usuarioB) {
        grafo.eliminarArista(usuarioA, usuarioB);
    }

    public ListaEnlazada<String> amigos(String usuario) {
        return grafo.vecinos(usuario);
    }

    public ListaEnlazada<String> usuarios() {
        return grafo.vertices();
    }

    public ListaEnlazada<Recomendacion> recomendar(String usuario) {
        ListaEnlazada<String> amigosDirectos = grafo.vecinos(usuario);
        String nombreUsuario = usuario.trim();
        VectorDinamico<Recomendacion> candidatos = new VectorDinamico<>();
        for (String amigo : amigosDirectos) {
            for (String segundoGrado : grafo.vecinos(amigo)) {
                if (segundoGrado.equals(nombreUsuario) || amigosDirectos.contiene(segundoGrado)) {
                    continue;
                }
                int posicion = posicionDe(candidatos, segundoGrado);
                if (posicion < 0) {
                    candidatos.agregar(new Recomendacion(segundoGrado, 1));
                } else {
                    candidatos.obtener(posicion).incrementar();
                }
            }
        }
        ordenar(candidatos);
        ListaEnlazada<Recomendacion> resultado = new ListaEnlazada<>();
        for (Recomendacion r : candidatos) {
            resultado.agregarFinal(r);
        }
        return resultado;
    }

    private int posicionDe(VectorDinamico<Recomendacion> candidatos, String nombre) {
        for (int i = 0; i < candidatos.tamano(); i++) {
            if (candidatos.obtener(i).getNombre().equals(nombre)) {
                return i;
            }
        }
        return -1;
    }

    private void ordenar(VectorDinamico<Recomendacion> candidatos) {
        for (int i = 1; i < candidatos.tamano(); i++) {
            Recomendacion clave = candidatos.obtener(i);
            int j = i - 1;
            while (j >= 0 && debeIrAntes(clave, candidatos.obtener(j))) {
                candidatos.establecer(j + 1, candidatos.obtener(j));
                j--;
            }
            candidatos.establecer(j + 1, clave);
        }
    }

    private boolean debeIrAntes(Recomendacion a, Recomendacion b) {
        if (a.getAmigosEnComun() != b.getAmigosEnComun()) {
            return a.getAmigosEnComun() > b.getAmigosEnComun();
        }
        return a.getNombre().compareTo(b.getNombre()) < 0;
    }
}
