# Preparacion para la comprobacion individual

El docente hara una pregunta sobre tu codigo. Estas son las cuatro del examen, con la respuesta y el lugar exacto del codigo.

## 1. Eliminacion de un nodo del ABB con dos hijos

Archivo: `src/estructuras/ArbolBinarioBusqueda.java`, metodo privado `eliminar(Nodo, int)`.

- Se localiza el nodo comparando la matricula (menor a la izquierda, mayor a la derecha).
- Si tiene dos hijos, se busca el **sucesor inorden**: el minimo del subarbol derecho (`minimo(nodo.derecho)`).
- Se copia el dato del sucesor en el nodo que se elimina y despues se borra el sucesor del subarbol derecho. El sucesor no tiene hijo izquierdo, por eso su eliminacion cae en el caso de cero o un hijo.
- Ejemplo del caso: al eliminar 30 (hijos 20 y 40), el sucesor es 40. El inorden queda 20, 40, 50, 60, 70, 80 y el preorden 50, 40, 20, 70, 60, 80.
- Complejidad: O(h).

## 2. Uso de la cola en BFS

Archivo: `src/estructuras/Grafo.java`, metodo `bfs`.

- La cola FIFO garantiza que se visiten primero todos los vecinos a distancia 1, luego los de distancia 2 y asi sucesivamente (recorrido por niveles).
- Se marca el vertice como visitado **al encolarlo**, no al sacarlo, para que no entre dos veces a la cola.
- Se agrega al resultado al desencolar. Desde PC1 el orden es PC1, SW1, PC3, SRV1, PC2.
- Si se usara una pila en lugar de la cola, el recorrido seria en profundidad (DFS).
- Complejidad: O(V + E). Lo que no se alcanza (PC4) queda sin marcar y `noAlcanzables` lo informa.

## 3. Exclusion de amigos directos en las recomendaciones

Archivo: `src/servicios/ServicioRedSocial.java`, metodo `recomendar`.

- Para cada amigo directo se recorren sus amigos (segundo grado).
- Se descarta a la persona si es el propio usuario (`segundoGrado.equals(nombreUsuario)`), porque cada amigo de Ana tiene a Ana como amiga, o si ya es amigo directo (`amigosDirectos.contiene(segundoGrado)`).
- Los candidatos restantes acumulan un contador: cada camino por un amigo distinto suma uno. Diego llega por Beto y por Carla (2); Elena solo por Carla (1).
- Se ordena de mayor a menor numero de amigos en comun y, en empate, alfabeticamente.

## 4. Eliminacion de aristas entrantes a un vertice

Archivo: `src/estructuras/Grafo.java`, metodo `eliminarAristasEntrantes`.

- Con listas de adyacencia cada vertice solo conoce sus aristas **salientes**. Para quitar las que llegan a un vertice hay que revisar la lista de todos los demas vertices y borrar la arista cuyo destino sea ese vertice.
- Por eso el costo es O(V + E).
- `eliminarVertice` primero llama a este metodo y luego quita el vertice, para no dejar aristas apuntando a un vertice inexistente.

## Preguntas adicionales posibles

- **Vector o lista enlazada:** el vector accede por indice en O(1) pero eliminar en medio desplaza elementos, O(n). La lista agrega al final en O(1) gracias al puntero al ultimo nodo, pero buscar es O(n). Ambos se usan detras de la misma interfaz `AlmacenEstudiantes`.
- **Por que un ABB y no la lista para buscar:** O(log n) en promedio contra O(n). En el caso, buscar 80 cuesta 3 comparaciones con el ABB y 7 con la lista. En el peor caso, un ABB degenerado, tambien es O(n).
- **Como funciona deshacer:** una pila guarda cada operacion reversible con el dato necesario para revertirla (el estudiante eliminado o el estado anterior).
- **Por que el grafo del laboratorio es dirigido:** el caso lo define con flechas y la direccion cambia que equipos se alcanzan desde PC1.
