package estructuras;

public class Grafo {

    private static class Vertice {
        private final String nombre;
        private final ListaEnlazada<Arista> adyacentes = new ListaEnlazada<>();
        private boolean visitado;

        private Vertice(String nombre) {
            this.nombre = nombre;
        }
    }

    private static class Arista {
        private final Vertice destino;
        private final int peso;

        private Arista(Vertice destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    private final boolean dirigido;
    private final VectorDinamico<Vertice> vertices = new VectorDinamico<>();

    public Grafo(boolean dirigido) {
        this.dirigido = dirigido;
    }

    public boolean esDirigido() {
        return dirigido;
    }

    public void agregarVertice(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del vertice no puede ser nulo ni vacio");
        }
        if (buscarVertice(nombre) != null) {
            throw new IllegalArgumentException("El vertice ya existe: " + nombre.trim());
        }
        vertices.agregar(new Vertice(nombre.trim()));
    }

    public void agregarArista(String origen, String destino, int peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso de la arista debe ser positivo");
        }
        Vertice o = obtenerVertice(origen);
        Vertice d = obtenerVertice(destino);
        if (o == d) {
            throw new IllegalArgumentException("No se permiten aristas de un vertice a si mismo: " + o.nombre);
        }
        if (buscarArista(o, d) != null) {
            throw new IllegalArgumentException("La arista ya existe: " + o.nombre + " -> " + d.nombre);
        }
        o.adyacentes.agregarFinal(new Arista(d, peso));
        if (!dirigido) {
            d.adyacentes.agregarFinal(new Arista(o, peso));
        }
    }

    public void eliminarArista(String origen, String destino) {
        Vertice o = obtenerVertice(origen);
        Vertice d = obtenerVertice(destino);
        Arista directa = buscarArista(o, d);
        if (directa == null) {
            throw new IllegalArgumentException("La arista no existe: " + o.nombre + " -> " + d.nombre);
        }
        o.adyacentes.eliminar(directa);
        if (!dirigido) {
            Arista inversa = buscarArista(d, o);
            if (inversa != null) {
                d.adyacentes.eliminar(inversa);
            }
        }
    }

    public int eliminarAristasEntrantes(String nombre) {
        Vertice objetivo = obtenerVertice(nombre);
        int eliminadas = 0;
        for (Vertice v : vertices) {
            Arista entrante = buscarArista(v, objetivo);
            if (entrante != null) {
                v.adyacentes.eliminar(entrante);
                eliminadas++;
            }
        }
        return eliminadas;
    }

    public void eliminarVertice(String nombre) {
        Vertice objetivo = obtenerVertice(nombre);
        eliminarAristasEntrantes(objetivo.nombre);
        vertices.eliminarEn(vertices.indiceDe(objetivo));
    }

    public boolean existeVertice(String nombre) {
        return buscarVertice(nombre) != null;
    }

    public boolean existeArista(String origen, String destino) {
        Vertice o = buscarVertice(origen);
        Vertice d = buscarVertice(destino);
        if (o == null || d == null) {
            return false;
        }
        return buscarArista(o, d) != null;
    }

    public int peso(String origen, String destino) {
        Vertice o = obtenerVertice(origen);
        Vertice d = obtenerVertice(destino);
        Arista arista = buscarArista(o, d);
        if (arista == null) {
            throw new IllegalArgumentException("La arista no existe: " + o.nombre + " -> " + d.nombre);
        }
        return arista.peso;
    }

    public ListaEnlazada<String> vecinos(String nombre) {
        Vertice vertice = obtenerVertice(nombre);
        ListaEnlazada<String> resultado = new ListaEnlazada<>();
        for (Arista a : vertice.adyacentes) {
            resultado.agregarFinal(a.destino.nombre);
        }
        return resultado;
    }

    public ListaEnlazada<String> vertices() {
        ListaEnlazada<String> resultado = new ListaEnlazada<>();
        for (Vertice v : vertices) {
            resultado.agregarFinal(v.nombre);
        }
        return resultado;
    }

    public ListaEnlazada<String> bfs(String origen) {
        Vertice inicio = prepararRecorrido(origen);
        ListaEnlazada<String> orden = new ListaEnlazada<>();
        Cola<Vertice> cola = new Cola<>();
        inicio.visitado = true;
        cola.encolar(inicio);
        while (!cola.estaVacia()) {
            Vertice actual = cola.desencolar();
            orden.agregarFinal(actual.nombre);
            for (Arista a : actual.adyacentes) {
                if (!a.destino.visitado) {
                    a.destino.visitado = true;
                    cola.encolar(a.destino);
                }
            }
        }
        return orden;
    }

    public ListaEnlazada<String> dfs(String origen) {
        Vertice inicio = prepararRecorrido(origen);
        ListaEnlazada<String> orden = new ListaEnlazada<>();
        dfs(inicio, orden);
        return orden;
    }

    public ListaEnlazada<String> noAlcanzables(String origen) {
        bfs(origen);
        ListaEnlazada<String> resultado = new ListaEnlazada<>();
        for (Vertice v : vertices) {
            if (!v.visitado) {
                resultado.agregarFinal(v.nombre);
            }
        }
        return resultado;
    }

    public boolean hayCamino(String origen, String destino) {
        Vertice objetivo = obtenerVertice(destino);
        bfs(origen);
        return objetivo.visitado;
    }

    public int cantidadVertices() {
        return vertices.tamano();
    }

    public int cantidadAristas() {
        int total = 0;
        for (Vertice v : vertices) {
            total += v.adyacentes.tamano();
        }
        return dirigido ? total : total / 2;
    }

    public String describir() {
        StringBuilder sb = new StringBuilder();
        for (Vertice v : vertices) {
            sb.append(v.nombre).append(" ->");
            if (v.adyacentes.estaVacia()) {
                sb.append(" (sin conexiones)");
            }
            boolean primero = true;
            for (Arista a : v.adyacentes) {
                sb.append(primero ? " " : ", ").append(a.destino.nombre).append("(").append(a.peso).append(")");
                primero = false;
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    private void dfs(Vertice vertice, ListaEnlazada<String> orden) {
        vertice.visitado = true;
        orden.agregarFinal(vertice.nombre);
        for (Arista a : vertice.adyacentes) {
            if (!a.destino.visitado) {
                dfs(a.destino, orden);
            }
        }
    }

    private Vertice prepararRecorrido(String origen) {
        if (vertices.estaVacio()) {
            throw new IllegalStateException("El grafo esta vacio");
        }
        Vertice inicio = obtenerVertice(origen);
        for (Vertice v : vertices) {
            v.visitado = false;
        }
        return inicio;
    }

    private Vertice buscarVertice(String nombre) {
        if (nombre == null) {
            return null;
        }
        String limpio = nombre.trim();
        for (Vertice v : vertices) {
            if (v.nombre.equals(limpio)) {
                return v;
            }
        }
        return null;
    }

    private Vertice obtenerVertice(String nombre) {
        Vertice v = buscarVertice(nombre);
        if (v == null) {
            throw new IllegalArgumentException("El vertice no existe: " + nombre);
        }
        return v;
    }

    private Arista buscarArista(Vertice origen, Vertice destino) {
        for (Arista a : origen.adyacentes) {
            if (a.destino == destino) {
                return a;
            }
        }
        return null;
    }
}
