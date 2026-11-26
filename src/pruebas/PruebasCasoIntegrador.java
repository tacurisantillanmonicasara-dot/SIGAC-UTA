package pruebas;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import servicios.CasoIntegrador;
import servicios.Formato;

public class PruebasCasoIntegrador {

    public void ejecutar(Verificador v) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream captura = new PrintStream(buffer);
        CasoIntegrador caso = new CasoIntegrador();
        caso.ejecutar(captura);
        captura.flush();
        String texto = buffer.toString();

        v.afirmar("[NORMAL] Caso: inorden inicial 20..80", texto.contains("ABB inorden:   20, 30, 40, 50, 60, 70, 80"));
        v.afirmar("[NORMAL] Caso: inorden tras eliminar 30", texto.contains("ABB inorden:   20, 40, 50, 60, 70, 80"));
        v.afirmar("[NORMAL] Caso: tres solicitudes atendidas en orden FIFO",
                texto.indexOf("Solicitud #1") < texto.indexOf("Solicitud #2") && texto.indexOf("Solicitud #2") < texto.indexOf("Solicitud #3"));
        v.afirmar("[NORMAL] Caso: dos operaciones deshechas en orden LIFO", texto.indexOf("ACTUALIZAR matricula 60") < texto.indexOf("ELIMINAR matricula 30"));
        v.afirmar("[NORMAL] Caso: BFS desde PC1", texto.contains("BFS desde PC1: PC1, SW1, PC3, SRV1, PC2"));
        v.afirmar("[NORMAL] Caso: PC4 no alcanzable", texto.contains("No alcanzables desde PC1: PC4"));
        v.afirmar("[NORMAL] Caso: conectividad actualizada tras eliminar arista", texto.contains("No alcanzables desde PC1: SRV1, PC2, PC4"));
        v.afirmar("[NORMAL] Caso: Diego con dos amigos en comun", texto.contains("Diego (2 amigos en comun)"));
        v.afirmar("[NORMAL] Caso: Elena con un amigo en comun", texto.contains("Elena (1 amigo en comun)"));
        v.afirmarIgual("[NORMAL] Caso: estado final con siete estudiantes", "20, 30, 40, 50, 60, 70, 80", Formato.matriculas(caso.getGestor().inorden()));
        v.afirmarIgual("[NORMAL] Caso: cola de atencion queda vacia", 0, caso.getAtencion().cantidadPendientes());
    }
}
