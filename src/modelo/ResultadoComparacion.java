package modelo;

public class ResultadoComparacion {

    private final int matricula;
    private final boolean encontrado;
    private final int comparacionesSecuencial;
    private final int comparacionesAbb;

    public ResultadoComparacion(int matricula, boolean encontrado, int comparacionesSecuencial, int comparacionesAbb) {
        this.matricula = matricula;
        this.encontrado = encontrado;
        this.comparacionesSecuencial = comparacionesSecuencial;
        this.comparacionesAbb = comparacionesAbb;
    }

    public int getMatricula() {
        return matricula;
    }

    public boolean isEncontrado() {
        return encontrado;
    }

    public int getComparacionesSecuencial() {
        return comparacionesSecuencial;
    }

    public int getComparacionesAbb() {
        return comparacionesAbb;
    }

    @Override
    public String toString() {
        return "Matricula " + matricula + (encontrado ? " encontrada" : " no encontrada")
                + " | secuencial: " + comparacionesSecuencial + " comparaciones | ABB: " + comparacionesAbb + " comparaciones";
    }
}
