package estructuras;

public class NodoGeneral {

    private final String etiqueta;
    private final ListaEnlazada<NodoGeneral> hijos = new ListaEnlazada<>();

    public NodoGeneral(String etiqueta) {
        if (etiqueta == null || etiqueta.isBlank()) {
            throw new IllegalArgumentException("La etiqueta del nodo no puede ser nula ni vacia");
        }
        this.etiqueta = etiqueta.trim();
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public ListaEnlazada<NodoGeneral> getHijos() {
        return hijos;
    }

    public boolean esHoja() {
        return hijos.estaVacia();
    }
}
