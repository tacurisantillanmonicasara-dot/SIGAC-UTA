# Guia paso a paso: del proyecto local a GitHub (trabajo individual)

## 1. Instalar y configurar Git (una sola vez)

1. Instalar Git: https://git-scm.com/downloads
2. Comprobar: `git --version`
3. Configurar nombre y correo. Usar **el mismo correo de tu cuenta de GitHub** para que los commits aparezcan a tu nombre:

```
git config --global user.name "Tu Nombre Apellido"
git config --global user.email "tu_correo@ejemplo.com"
git config --global init.defaultBranch main
git config --global --list
```

## 2. Crear el repositorio vacio en GitHub

1. Entrar a https://github.com e iniciar sesion.
2. Boton **New** (o el signo + arriba a la derecha, New repository).
3. Repository name: `SIGAC-UTA`.
4. Publico o privado segun indique el docente. Si es privado, agregar al docente en Settings, Collaborators.
5. **No marcar** Add a README, .gitignore ni licencia (el proyecto ya los trae).
6. Pulsar **Create repository** y copiar la URL, por ejemplo `https://github.com/TU_USUARIO/SIGAC-UTA.git`.

## 3. Preparar el proyecto

1. Descomprimir `SIGAC-UTA.zip`.
2. Abrir una terminal en la carpeta `SIGAC-UTA` (la que contiene `src`, `docs` y `README.md`).
3. Comprobar que compila y pasa las pruebas antes de subir:

Linux o macOS:

```
find src -name "*.java" > fuentes.txt
javac -d out @fuentes.txt
java -cp out pruebas.EjecutorPruebas
```

Windows (simbolo del sistema):

```
dir /s /b src\*.java > fuentes.txt
javac -d out @fuentes.txt
java -cp out pruebas.EjecutorPruebas
```

Debe terminar con 169 aprobadas y 0 falladas.

## 4. Crear el repositorio local y subir por modulos

Ejecutar en orden. Cada `git commit` guarda un modulo, de modo que el historial muestre el avance:

```
git init -b main

git add .gitignore README.md
git commit -m "Base: estructura del proyecto y .gitignore"

git add src/modelo/Estudiante.java src/estructuras/ListaEnlazada.java src/estructuras/VectorDinamico.java src/servicios/AlmacenEstudiantes.java src/servicios/AlmacenLista.java src/servicios/AlmacenVector.java
git commit -m "M1: lista enlazada, vector dinamico y almacenes de estudiantes"

git add src/estructuras/Pila.java src/estructuras/Cola.java src/modelo/Operacion.java src/modelo/TipoOperacion.java src/modelo/SolicitudLaboratorio.java src/servicios/ServicioAtencion.java
git commit -m "M2: pila de historial, cola FIFO y atencion de solicitudes"

git add src/estructuras/NodoGeneral.java src/estructuras/ArbolGeneral.java src/estructuras/ArbolBinarioBusqueda.java src/modelo/ResultadoComparacion.java src/servicios/GestorEstudiantes.java
git commit -m "M3: arbol general, ABB e integracion en el gestor de estudiantes"

git add src/estructuras/Grafo.java src/servicios/ServicioRedLaboratorio.java
git commit -m "M4: grafo dinamico, BFS, DFS, conectividad y eliminacion de aristas"

git add src/modelo/Recomendacion.java src/servicios/ServicioRedSocial.java
git commit -m "M5: recomendacion de contactos de segundo grado"

git add src/servicios/Formato.java src/servicios/CasoIntegrador.java src/app
git commit -m "M6: menu Java y caso integrador"

git add src/pruebas
git commit -m "Pruebas: 169 verificaciones normales, extremas y erroneas"

git add docs
git commit -m "Docs: matriz de pruebas, guias, contribuciones y salidas de ejecucion"

git status
git log --oneline
```

`git status` debe decir `nothing to commit, working tree clean`. Si aparece algo en rojo o en verde, es un archivo que falto agregar.

## 5. Enlazar con GitHub y subir

```
git remote add origin https://github.com/TU_USUARIO/SIGAC-UTA.git
git push -u origin main
```

**Autenticacion:** GitHub ya no acepta la contrasena de la cuenta por HTTPS. Usa una de estas opciones:

- Git Credential Manager (viene con Git para Windows): abre el navegador y autoriza.
- Personal Access Token: GitHub, Settings, Developer settings, Personal access tokens, con permiso `repo`. Se pega como contrasena.
- GitHub CLI: `gh auth login`.

Refrescar la pagina del repositorio: deben verse `src`, `docs` y `README.md`, y 9 commits.

## 6. Capturas y ajustes finales

1. Tomar las capturas descritas en `docs/matriz-pruebas.md` y guardarlas en `docs/capturas/`.
2. En `README.md`, cambiar "Sarita" por tu nombre completo si lo deseas.
3. Subir los cambios:

```
git add .
git commit -m "Docs: agregar capturas de ejecucion"
git push
```

## 7. Verificacion final como la haria el docente

```
git clone https://github.com/TU_USUARIO/SIGAC-UTA.git prueba-final
cd prueba-final
find src -name "*.java" > fuentes.txt
javac -d out @fuentes.txt
java -cp out pruebas.EjecutorPruebas
```

En Windows reemplazar la linea de `find` por `dir /s /b src\*.java > fuentes.txt`. Opcional, marcar la version entregada:

```
git tag -a v1.0 -m "Entrega del examen integrador"
git push origin v1.0
```

Entregar la URL del repositorio.

## 8. Problemas frecuentes

| Problema | Solucion |
| --- | --- |
| `fatal: not a git repository` | La terminal no esta en la carpeta del proyecto. Usar `cd` hasta la que contiene `.git`. |
| `remote origin already exists` | `git remote set-url origin URL_CORRECTA` |
| `error: failed to push` (rama desactualizada) | `git pull --rebase` y luego `git push` |
| Se subio `out/` o `.idea/` por error | `git rm -r --cached out .idea`, confirmar que estan en `.gitignore`, commit y push. |
| Los commits salen con otro nombre o correo | Revisar `git config user.name` y `git config user.email` antes de hacer los commits. |
| `Permission denied` o `403` al hacer push | Renovar el token de acceso o revisar que la URL sea de tu cuenta. |
| IntelliJ no reconoce las clases | Clic derecho en `src`, Mark Directory as, Sources Root. |
