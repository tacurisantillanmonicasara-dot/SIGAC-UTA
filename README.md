# SIGAC-UTA: Sistema Inteligente de Gestion Academica y Conectividad

Examen Practico Integrador de Estructura de Datos. Universidad Tecnica de Ambato, FISEI, Carrera de Software.

Prototipo en Java que integra vectores, listas enlazadas, pilas, colas, arboles generales, arboles binarios de busqueda (ABB), grafos dinamicos, BFS, DFS y un algoritmo de recomendacion de contactos. Todas las estructuras centrales estan implementadas a mano: no se usa `TreeMap`, `TreeSet`, `ArrayList`, `LinkedList`, `HashMap` ni bibliotecas de grafos.

## Autora

Sarita (trabajo individual). Carrera de Software, FISEI, Universidad Tecnica de Ambato.

## Requisitos

- JDK 17 o superior (probado con JDK 21).
- Git.
- No hay dependencias externas.

## Estructura del proyecto

```
SIGAC-UTA/
  src/
    modelo/        Estudiante, Operacion, SolicitudLaboratorio, Recomendacion, ResultadoComparacion
    estructuras/   ListaEnlazada, VectorDinamico, Pila, Cola, ArbolGeneral, ArbolBinarioBusqueda, Grafo
    servicios/     GestorEstudiantes, ServicioAtencion, ServicioRedLaboratorio, ServicioRedSocial, CasoIntegrador
    pruebas/       Verificador, PruebasEstructuras, PruebasGrafos, PruebasServicios, PruebasCasoIntegrador, EjecutorPruebas
    app/           Main, MenuSigac
  docs/            matriz-pruebas.md, contribuciones.md, guia-git.md, preguntas-comprobacion.md, salidas y capturas
  README.md
```

## Compilar y ejecutar

Desde la raiz del proyecto.

Linux o macOS:

```
find src -name "*.java" > fuentes.txt
javac -d out @fuentes.txt
java -cp out app.Main
java -cp out pruebas.EjecutorPruebas
```

Windows (simbolo del sistema):

```
dir /s /b src\*.java > fuentes.txt
javac -d out @fuentes.txt
java -cp out app.Main
java -cp out pruebas.EjecutorPruebas
```

IntelliJ IDEA: abrir la carpeta, marcar `src` como Sources Root (clic derecho, Mark Directory as, Sources Root) y ejecutar `app.Main` o `pruebas.EjecutorPruebas`.

En el menu principal, la opcion 6 ejecuta el caso integrador completo y muestra cada resultado exigido por el examen.

## Modulos

| Modulo | Implementacion |
| --- | --- |
| M1 | `VectorDinamico`, `ListaEnlazada`, `AlmacenVector`, `AlmacenLista`, `GestorEstudiantes` |
| M2 | `Cola` (solicitudes FIFO en `ServicioAtencion`), `Pila` (historial LIFO en `GestorEstudiantes`) |
| M3 | `ArbolGeneral` (jerarquia), `ArbolBinarioBusqueda` (indice por matricula) |
| M4 | `Grafo`, `ServicioRedLaboratorio` (BFS, DFS, eliminacion de aristas, no alcanzables) |
| M5 | `ServicioRedSocial.recomendar` |
| M6 | `MenuSigac`, `CasoIntegrador`, paquete `pruebas` |

## Decisiones de diseno (para que las pruebas sean reproducibles)

- **Orden de vecinos:** cada vertice guarda sus vecinos en una lista enlazada en el orden en que se insertaron las aristas. BFS y DFS recorren los vecinos en ese orden.
- **Direccion de aristas:** la red de laboratorio es un grafo **dirigido y ponderado**, tal como indican las flechas del caso (`PC1 -> SW1 -> SRV1 -> PC2` y `PC1 -> PC3`). La red social es **no dirigida**: una amistad crea dos entradas de adyacencia, una por sentido.
- **Pesos de la red de laboratorio:** PC1->SW1 = 1, SW1->SRV1 = 2, SRV1->PC2 = 1, PC1->PC3 = 4. PC4 queda aislado.
- **Eliminacion en el ABB:** hoja, se quita; un hijo, el hijo ocupa su lugar; dos hijos, se copia el **sucesor inorden** (minimo del subarbol derecho) y se elimina ese sucesor. Los duplicados se rechazan.
- **Historial reversible (pila):** son reversibles registrar, eliminar y actualizar un estudiante. Deshacer un registro lo elimina, deshacer una eliminacion lo reinserta (el ABB puede quedar con otra forma pero conserva el mismo inorden) y deshacer una actualizacion restaura los datos anteriores.
- **Recomendaciones:** se cuentan los amigos de los amigos, excluyendo al usuario y a sus amigos directos. Se ordena por amigos en comun de mayor a menor y, en empate, alfabeticamente.
- **Jerarquia:** Universidad -> Facultad -> Carrera -> Estudiantes. Un estudiante solo puede registrarse en un nodo que sea carrera (nivel 2). Cada nodo tiene etiqueta unica.
- **Almacen intercambiable:** `GestorEstudiantes` recibe un `AlmacenEstudiantes`. El menu usa `AlmacenLista`; las pruebas ejecutan los mismos casos con `AlmacenLista` y `AlmacenVector`.

## Complejidad temporal

n = elementos, h = altura del ABB, V = vertices, E = aristas, k = amigos directos.

| Operacion | Mejor / promedio | Peor caso | Nota |
| --- | --- | --- | --- |
| `ListaEnlazada.agregarFinal` | O(1) | O(1) | mantiene puntero al ultimo nodo |
| `ListaEnlazada` busqueda por valor | O(1) | O(n) | busqueda secuencial |
| `VectorDinamico.agregar` | O(1) amortizado | O(n) | duplica la capacidad al llenarse |
| `VectorDinamico.eliminarEn` | O(n) | O(n) | desplaza los elementos siguientes |
| `Pila.apilar` / `desapilar` | O(1) | O(1) | |
| `Cola.encolar` / `desencolar` | O(1) | O(1) | |
| `ArbolBinarioBusqueda.insertar` / `buscar` / `eliminar` | O(log n) | O(n) | O(h); el peor caso es un ABB degenerado |
| Recorridos del ABB y del arbol general | O(n) | O(n) | |
| `Grafo.bfs` / `dfs` | O(V + E) | O(V + E) | listas de adyacencia; la busqueda del origen por nombre cuesta O(V) |
| `Grafo.agregarArista` / `eliminarArista` | O(V + grado) | O(V + grado) | O(V) por localizar los vertices por nombre |
| `Grafo.eliminarAristasEntrantes` | O(V + E) | O(V + E) | las listas solo guardan aristas salientes |
| `ServicioRedSocial.recomendar` | depende de k y de los candidatos | O(k * m * c + c^2) | m = amigos de cada amigo, c = candidatos; ordenamiento por insercion |

Comparacion de busqueda sobre la matricula 80 del caso (7 estudiantes): secuencial 7 comparaciones, ABB 3 comparaciones.

## Pruebas

`pruebas.EjecutorPruebas` ejecuta 169 verificaciones (normales, extremas y erroneas) sin necesidad de JUnit y termina con codigo de salida distinto de cero si alguna falla. La matriz esta en [docs/matriz-pruebas.md](docs/matriz-pruebas.md). Salidas guardadas en `docs/salida-pruebas.txt` y `docs/salida-caso-integrador.txt`.

## Trazabilidad en GitHub

El historial se construyo en commits por modulo (M1 a M6, pruebas y documentacion). Detalle en [docs/contribuciones.md](docs/contribuciones.md) y guia de uso de Git en [docs/guia-git.md](docs/guia-git.md). Preguntas de comprobacion individual: [docs/preguntas-comprobacion.md](docs/preguntas-comprobacion.md).
