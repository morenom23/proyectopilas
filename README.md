# BandejaDocumentos — Pila de Documentos de Oficina

## Enunciado

Aplicacion en Java que simula una **bandeja de documentos** de oficina. Los documentos se apilan uno sobre otro y solo se puede acceder al que esta arriba, tal como funciona una bandeja fisica.

El programa funciona en consola con el siguiente menu:

```
===== Bandeja de Documentos =====
[1] Colocar documento (push)
[2] Retirar documento (pop)
[3] Ver documento superior (peek)
[4] ¿Bandeja vacia? (isEmpty)
[5] Mostrar todos los documentos
[0] Salir
```

### Reglas de funcionamiento

| Opcion | Accion |
|--------|--------|
| Colocar documento (push) | El usuario ingresa el nombre del documento. Se coloca encima de la pila. |
| Retirar documento (pop) | Se retira el documento de arriba y se muestra cual era. |
| Ver documento superior (peek) | Muestra el documento de arriba sin retirarlo. |
| Bandeja vacia? (isEmpty) | Indica si la bandeja tiene documentos o no. |
| Mostrar todos | Recorre la pila de arriba hacia abajo mostrando todos los documentos. |

### Requisitos tecnicos

- Pila manual con nodos (lista ligada simple).
- Metodos obligatorios: `push()`, `pop()`, `peek()`, `isEmpty()`.
- No usar `java.util.Stack`.

### Estructura de clases

| Clase | Responsabilidad |
|-------|----------------|
| `Nodo` | Almacena el dato (nombre del documento) y puntero al siguiente |
| `Pila` | Estructura LIFO con push, pop, peek, isEmpty y mostrar |
| `Principal` | Menu interactivo en consola |

---

## Conceptos clave

### Pila (Stack)

Estructura de datos lineal que sigue el principio **LIFO** (Last In, First Out): el ultimo elemento en entrar es el primero en salir. Funciona como una pila de platos: solo se puede poner o quitar el de arriba.

### Nodo

Unidad basica de la estructura. Cada nodo contiene un **dato** (el nombre del documento) y un **puntero** (`siguiente`) que apunta al nodo que esta debajo de el en la pila.

### Lista ligada simple

Forma de implementar la pila sin arreglos. Los nodos se conectan entre si mediante punteros, formando una cadena. El acceso siempre se hace desde el **tope** (cima).

### Operaciones principales

- **push(dato):** Crea un nuevo nodo, lo enlaza al tope actual y lo convierte en el nuevo tope.
- **pop():** Guarda el dato del tope, mueve el tope al nodo siguiente y retorna el dato retirado.
- **peek():** Retorna el dato del tope sin modificar la pila.
- **isEmpty():** Verifica si el tope es `null` (pila vacia).

---

## Comandos Git

```bash
# Configuracion inicial
git init                          # Inicializar repositorio
git config user.name "Tu Nombre"  # Configurar nombre
git config user.email "tu@email"  # Configurar email

# Flujo basico de trabajo
git status                        # Ver estado de archivos
git add .                         # Agregar todos los archivos al staging
git add archivo.java              # Agregar un archivo especifico
git commit -m "mensaje"           # Crear un commit con mensaje

# Ver historial
git log                           # Ver historial de commits
git log --oneline                 # Historial resumido en una linea

# Ramas
git branch                        # Ver ramas existentes
git branch nombre-rama            # Crear nueva rama
git checkout nombre-rama          # Cambiar de rama
git checkout -b nombre-rama       # Crear y cambiar de rama
git merge nombre-rama             # Fusionar rama actual con otra

# Repositorio remoto (GitHub)
git remote add origin URL         # Conectar con repositorio remoto
git push -u origin main           # Subir cambios al remoto (primera vez)
git push                          # Subir cambios (siguientes veces)
git pull                          # Descargar cambios del remoto
git clone URL                     # Clonar un repositorio existente
```
