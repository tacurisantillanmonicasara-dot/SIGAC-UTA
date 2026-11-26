package estructuras;

public class ArbolGeneral {

    private final NodoGeneral raiz;

    public ArbolGeneral(String etiquetaRaiz) {
        this.raiz = new NodoGeneral(etiquetaRaiz);
    }

    public String getRaiz() {
        return raiz.getEtiqueta();
    }

    public boolean existe(String etiqueta) {
        return buscarNodo(raiz, etiqueta) != null;
    }

    public void agregarHijo(String etiquetaPadre, String etiquetaHijo) {
        if (etiquetaHijo == null || etiquetaHijo.isBlank()) {
            throw new IllegalArgumentException("La etiqueta del hijo no puede ser nula ni vacia");
        }
        NodoGeneral padre = buscarNodo(raiz, etiquetaPadre);
        if (padre == null) {
            throw new IllegalArgumentException("El nodo padre no existe: " + etiquetaPadre);
        }
        if (buscarNodo(raiz, etiquetaHijo) != null) {
            throw new IllegalArgumentException("El nodo ya existe en el arbol: " + etiquetaHijo);
        }
        padre.getHijos().agregarFinal(new NodoGeneral(etiquetaHijo));
    }

    public boolean eliminar(String etiqueta) {
        if (etiqueta == null || etiqueta.isBlank()) {
            throw new IllegalArgumentException("La etiqueta no puede ser nula ni vacia");
        }
        if (raiz.getEtiqueta().equals(etiqueta.trim())) {
            throw new IllegalArgumentException("No se puede eliminar la raiz del arbol");
        }
        NodoGeneral padre = buscarPadre(raiz, etiqueta.trim());
        if (padre == null) {
            return false;
        }
        NodoGeneral objetivo = null;
        for (NodoGeneral hijo : padre.getHijos()) {
            if (hijo.getEtiqueta().equals(etiqueta.trim())) {
                objetivo = hijo;
            }
        }
        return padre.getHijos().eliminar(objetivo);
    }

    public ListaEnlazada<String> hijosDe(String etiqueta) {
        NodoGeneral nodo = buscarNodo(raiz, etiqueta);
        if (nodo == null) {
            throw new IllegalArgumentException("El nodo no existe: " + etiqueta);
        }
        ListaEnlazada<String> resultado = new ListaEnlazada<>();
        for (NodoGeneral hijo : nodo.getHijos()) {
            resultado.agregarFinal(hijo.getEtiqueta());
        }
        return resultado;
    }

    public int nivelDe(String etiqueta) {
        return nivelDe(raiz, etiqueta, 0);
    }

    public ListaEnlazada<String> preorden() {
        ListaEnlazada<String> resultado = new ListaEnlazada<>();
        preorden(raiz, resultado);
        return resultado;
    }

    public ListaEnlazada<String> posorden() {
        ListaEnlazada<String> resultado = new ListaEnlazada<>();
        posorden(raiz, resultado);
        return resultado;
    }

    public ListaEnlazada<String> porNiveles() {
        ListaEnlazada<String> resultado = new ListaEnlazada<>();
        Cola<NodoGeneral> cola = new Cola<>();
        cola.encolar(raiz);
        while (!cola.estaVacia()) {
            NodoGeneral actual = cola.desencolar();
            resultado.agregarFinal(actual.getEtiqueta());
            for (NodoGeneral hijo : actual.getHijos()) {
                cola.encolar(hijo);
            }
        }
        return resultado;
    }

    public int contarNodos() {
        return contarNodos(raiz);
    }

    public int contarHojas() {
        return contarHojas(raiz);
    }

    public int altura() {
        return altura(raiz);
    }

    public String imprimir() {
        StringBuilder sb = new StringBuilder();
        imprimir(raiz, 0, sb);
        return sb.toString();
    }

    private NodoGeneral buscarNodo(NodoGeneral nodo, String etiqueta) {
        if (etiqueta == null) {
            return null;
        }
        if (nodo.getEtiqueta().equals(etiqueta.trim())) {
            return nodo;
        }
        for (NodoGeneral hijo : nodo.getHijos()) {
            NodoGeneral encontrado = buscarNodo(hijo, etiqueta);
            if (encontrado != null) {
                return encontrado;
            }
        }
        return null;
    }

    private NodoGeneral buscarPadre(NodoGeneral nodo, String etiqueta) {
        for (NodoGeneral hijo : nodo.getHijos()) {
            if (hijo.getEtiqueta().equals(etiqueta)) {
                return nodo;
            }
            NodoGeneral encontrado = buscarPadre(hijo, etiqueta);
            if (encontrado != null) {
                return encontrado;
            }
        }
        return null;
    }

    private int nivelDe(NodoGeneral nodo, String etiqueta, int nivel) {
        if (etiqueta == null) {
            return -1;
        }
        if (nodo.getEtiqueta().equals(etiqueta.trim())) {
            return nivel;
        }
        for (NodoGeneral hijo : nodo.getHijos()) {
            int encontrado = nivelDe(hijo, etiqueta, nivel + 1);
            if (encontrado >= 0) {
                return encontrado;
            }
        }
        return -1;
    }

    private void preorden(NodoGeneral nodo, ListaEnlazada<String> resultado) {
        resultado.agregarFinal(nodo.getEtiqueta());
        for (NodoGeneral hijo : nodo.getHijos()) {
            preorden(hijo, resultado);
        }
    }

    private void posorden(NodoGeneral nodo, ListaEnlazada<String> resultado) {
        for (NodoGeneral hijo : nodo.getHijos()) {
            posorden(hijo, resultado);
        }
        resultado.agregarFinal(nodo.getEtiqueta());
    }

    private int contarNodos(NodoGeneral nodo) {
        int total = 1;
        for (NodoGeneral hijo : nodo.getHijos()) {
            total += contarNodos(hijo);
        }
        return total;
    }

    private int contarHojas(NodoGeneral nodo) {
        if (nodo.esHoja()) {
            return 1;
        }
        int total = 0;
        for (NodoGeneral hijo : nodo.getHijos()) {
            total += contarHojas(hijo);
        }
        return total;
    }

    private int altura(NodoGeneral nodo) {
        int maxima = 0;
        for (NodoGeneral hijo : nodo.getHijos()) {
            int alturaHijo = 1 + altura(hijo);
            if (alturaHijo > maxima) {
                maxima = alturaHijo;
            }
        }
        return maxima;
    }

    private void imprimir(NodoGeneral nodo, int profundidad, StringBuilder sb) {
        for (int i = 0; i < profundidad; i++) {
            sb.append("    ");
        }
        sb.append(profundidad == 0 ? "" : "+-- ").append(nodo.getEtiqueta()).append("\n");
        for (NodoGeneral hijo : nodo.getHijos()) {
            imprimir(hijo, profundidad + 1, sb);
        }
    }
}
