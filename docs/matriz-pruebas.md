# Matriz de pruebas

Ejecucion: `java -cp out pruebas.EjecutorPruebas`. Resultado actual: **169 aprobadas, 0 falladas** (ver `docs/salida-pruebas.txt`).

Tipos: **N** = normal, **X** = extrema (limite), **E** = erronea (debe lanzar excepcion o rechazar).

Las pruebas de `GestorEstudiantes` se ejecutan dos veces: con `AlmacenLista` y con `AlmacenVector`.

## M1. Vectores y listas enlazadas

| Id | Tipo | Escenario | Resultado esperado |
| --- | --- | --- | --- |
| M1-01 | N | Registrar 7 estudiantes del caso | 7 registros; listado en orden 50, 30, 70, 20, 40, 60, 80 |
| M1-02 | N | Buscar matricula 40 (ABB y secuencial) | Se encuentra con ambos metodos |
| M1-03 | N | Comparar busqueda de la matricula 80 | Secuencial 7 comparaciones, ABB 3 |
| M1-04 | E | Registrar matricula 50 repetida | `IllegalArgumentException`; el total sigue en 7 |
| M1-05 | E | Registrar `null`, matricula 0, nombre vacio, carrera inexistente | Se rechaza cada caso |
| M1-06 | E | Eliminar o actualizar matricula 999 | `IllegalArgumentException` |
| M1-07 | X | Buscar matricula inexistente | Devuelve `null`; la comparacion no la marca como encontrada |
| M1-08 | E | Eliminar con estructura vacia | `IllegalStateException` |
| M1-09 | N | Eliminar matricula 30 | Se quita del almacen, del ABB y de la jerarquia |
| M1-10 | X | Vector crece pasando la capacidad inicial (20 elementos) | 20 elementos intactos |
| M1-11 | N | Vector elimina el primer elemento | Los demas se desplazan |
| M1-12 | E | Lista y vector rechazan nulo e indice fuera de rango | Excepcion |
| M1-13 | X | Lista elimina el ultimo nodo y luego agrega | El puntero al ultimo se actualiza bien |

## M2. Pilas y colas

| Id | Tipo | Escenario | Resultado esperado |
| --- | --- | --- | --- |
| M2-01 | N | Encolar 3 solicitudes y atender 3 | Salen en orden A, B, C (FIFO) |
| M2-02 | E | Atender con la cola vacia | `IllegalStateException` |
| M2-03 | E | Solicitud con matricula inexistente o descripcion vacia | Se rechaza |
| M2-04 | N | Apilar 1, 2, 3 y desapilar | Sale 3, luego 2 (LIFO) |
| M2-05 | X | Pila y cola quedan vacias y se reutilizan | Funcionan despues de vaciarse |
| M2-06 | E | Desapilar o desencolar en estructura vacia | `IllegalStateException` |
| M2-07 | N | Deshacer dos registros seguidos | Se revierte primero el ultimo |
| M2-08 | N | Deshacer eliminacion y actualizacion | Se restaura el estudiante y el nombre anterior |
| M2-09 | E | Deshacer con historial vacio o agotado | `IllegalStateException` |

## M3. Arboles generales y ABB

| Id | Tipo | Escenario | Resultado esperado |
| --- | --- | --- | --- |
| M3-01 | N | Insertar 50, 30, 70, 20, 40, 60, 80 y recorrer inorden | 20, 30, 40, 50, 60, 70, 80 |
| M3-02 | N | Preorden y posorden del mismo ABB | 50, 30, 20, 40, 70, 60, 80 y 20, 40, 30, 60, 80, 70, 50 |
| M3-03 | N | Eliminar 30 (dos hijos) | Inorden 20, 40, 50, 60, 70, 80; preorden 50, 40, 20, 70, 60, 80 |
| M3-04 | N | Eliminar una hoja (20) y la raiz con dos hijos (50) | El inorden sigue ordenado |
| M3-05 | X | Eliminar el unico nodo | El ABB queda vacio |
| M3-06 | X | Insertar 1..5 en orden creciente | ABB degenerado con altura 4 |
| M3-07 | X | Eliminar matricula inexistente | Devuelve falso; el tamano no cambia |
| M3-08 | E | ABB: insertar duplicado o nulo; minimo o eliminar con ABB vacio | Excepcion |
| M3-09 | N | Arbol general: preorden, posorden, por niveles (usa cola) | Ordenes esperados |
| M3-10 | N | Arbol general: hojas, altura, nivel de un nodo | 3 hojas, altura 3, nivel 2 |
| M3-11 | N | Eliminar un subarbol completo | Desaparecen el nodo y sus descendientes |
| M3-12 | E | Padre inexistente, etiqueta duplicada, eliminar la raiz | `IllegalArgumentException` |
| M3-13 | N | Actualizar un estudiante a otra carrera | El nodo se mueve en la jerarquia |

## M4. Grafos, BFS, DFS y conectividad

| Id | Tipo | Escenario | Resultado esperado |
| --- | --- | --- | --- |
| M4-01 | N | Red del caso: 6 equipos | 6 vertices |
| M4-02 | N | BFS desde PC1 | PC1, SW1, PC3, SRV1, PC2 |
| M4-03 | N | DFS desde PC1 | PC1, SW1, SRV1, PC2, PC3 |
| M4-04 | N | Equipos no alcanzables desde PC1 | PC4 |
| M4-05 | N | Eliminar la arista SW1 -> SRV1 | BFS: PC1, SW1, PC3; no alcanzables: SRV1, PC2, PC4 |
| M4-06 | N | Grafo dirigido: camino de PC2 a PC1 | No existe |
| M4-07 | N | Eliminar aristas entrantes de un vertice | Devuelve la cantidad eliminada y ya no existen |
| M4-08 | N | Eliminar un vertice | Se quitan el vertice y todas las aristas que llegan a el |
| M4-09 | X | Grafo de un vertice; origen aislado (PC4) | El recorrido devuelve solo el origen |
| M4-10 | X | Grafo no dirigido con ciclo | DFS no repite vertices; 3 aristas |
| M4-11 | E | Grafo vacio, origen inexistente, vertice duplicado, arista duplicada, lazo, peso 0, eliminar arista inexistente | Excepcion |

## M5. Recomendaciones

| Id | Tipo | Escenario | Resultado esperado |
| --- | --- | --- | --- |
| M5-01 | N | Recomendar a Ana | Diego (2 amigos en comun), Elena (1) |
| M5-02 | N | La lista excluye a Ana y a sus amigos directos | Ni Ana, ni Beto, ni Carla aparecen |
| M5-03 | N | Recomendar a Diego | Ana (2), Elena (1) |
| M5-04 | N | Eliminar la amistad Carla-Elena | Para Ana solo queda Diego |
| M5-05 | X | Usuario sin amigos | Lista vacia |
| M5-06 | X | Empate de amigos en comun | Orden alfabetico |
| M5-07 | E | Usuario inexistente, amistad duplicada, amistad consigo mismo, nombre nulo | Excepcion |

## M6. Integracion

| Id | Tipo | Escenario | Resultado esperado |
| --- | --- | --- | --- |
| M6-01 | N | Caso integrador completo (`CasoIntegrador`) | Todos los resultados del apartado 6 del examen aparecen en la salida |
| M6-02 | N | Estado final | 7 estudiantes en inorden 20..80 y cola de atencion vacia |
| M6-03 | E | Prueba manual del menu: texto no numerico, opcion invalida y fin de entrada | Mensaje de error y el sistema sigue funcionando o cierra limpio |

## Capturas

Guardar en `docs/capturas/` las capturas de pantalla de:

1. `java -cp out pruebas.EjecutorPruebas` terminando en 169 aprobadas.
2. Menu principal, opcion 6 (caso integrador).
3. Un caso erroneo en el menu (por ejemplo, matricula duplicada).
