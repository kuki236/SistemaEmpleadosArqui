# SistemaEmpleadosV1

Sistema de consola en Java para administrar empleados y sueldos usando `RandomAccessFile`.

El proyecto permite registrar, listar, buscar, modificar y eliminar empleados, ademas de generar un conteo por rangos salariales y mostrar la cantidad total de registros almacenados.

## Proposito del proyecto

Este proyecto esta pensado como una practica de:

- Archivos de acceso directo
- Registros de longitud fija
- Manejo de datos persistentes sin base de datos
- Menu interactivo por consola

La informacion se guarda en un archivo binario local, por lo que los datos permanecen disponibles aunque cierres el programa.

## Tecnologia utilizada

- Lenguaje: Java
- API principal: `java.io.RandomAccessFile`
- Entrada por consola: `java.util.Scanner`
- Compilacion objetivo: Java 17

## Estructura del proyecto

```text
SistemaEmpleadosV1/
|-- build.xml
|-- manifest.mf
|-- nbproject/
|-- src/
|   |-- README.md
|   |-- docs/
|   |   `-- descripcion_v1.txt
|   `-- src/
|       `-- SistemaEmpleadosV1.java
|-- build/
`-- dist/
```

## Punto de entrada

- Clase principal: `src.SistemaEmpleadosV1`
- Metodo principal: `main(String[] args)`

## Como funciona

El sistema trabaja con registros de longitud fija dentro del archivo:

`data/EMPLEADOS.DAT`

La carpeta `data` se crea en el directorio desde donde se ejecuta la aplicacion.

Cada empleado ocupa siempre el mismo numero de bytes. Eso permite:

- Ir directo a un registro especifico
- Buscar por codigo sin cargar todo el archivo en memoria
- Modificar solo una parte de un registro
- Eliminar de forma logica sin borrar fisicamente el contenido

### Formato de cada registro

Cada registro se compone de estos campos:

| Campo | Tamano | Descripcion |
|---|---:|---|
| Estado | 1 | `A` = activo, `*` = eliminado logicamente |
| Codigo | 4 | Identificador del empleado |
| Nombre | 20 | Nombre del empleado |
| Sueldo | 8 | Sueldo en texto con formato fijo |

### Tamano total del registro

`1 + 4 + 20 + 8 = 33 caracteres`

## Reglas de negocio

- El codigo no puede estar vacio.
- El codigo no puede superar 4 caracteres.
- No se pueden registrar codigos repetidos.
- El nombre no puede estar vacio.
- El sueldo debe ser numerico y mayor o igual a 0.
- La eliminacion es logica, no fisica.
- Solo se muestran en listados los registros activos.

## Opciones del menu

### 1. Registrar empleado

Pide:

- Codigo
- Nombre
- Sueldo

Valida que el codigo no exista antes de guardar el registro.

### 2. Listar empleados

Muestra todos los empleados activos en formato de tabla.

### 3. Buscar empleado por codigo

Busca un empleado activo por su codigo y muestra sus datos completos.

### 4. Modificar sueldo

Ubica un empleado por codigo y actualiza solo el campo sueldo dentro del registro.

### 5. Eliminar empleado

Marca el registro con `*` en el campo de estado para que quede eliminado de forma logica.

### 6. Conteo por categorias salariales

Clasifica los sueldos activos en estos rangos:

- Menos de 5000
- 5000 a 9999.99
- 10000 a 14999.99
- 15000 o mas

### 7. Mostrar cantidad de registros

Muestra la cantidad total de registros almacenados en el archivo, incluyendo activos y eliminados logicamente.

### 0. Salir

Cierra el programa.

## Flujo de uso

1. Ejecuta la aplicacion.
2. Selecciona una opcion del menu.
3. Completa los datos solicitados.
4. Revisa el resultado.
5. Presiona Enter para volver al menu principal cuando el sistema lo pida.

## Mensajes y codificacion

El proyecto usa mensajes de consola sin caracteres especiales para evitar problemas de visualizacion en terminales que no esten configuradas en UTF-8.

Por eso veras textos como:

- `codigo`
- `opcion`
- `categorias`

en lugar de sus versiones con acentos.

## Archivo de datos

El archivo se crea automaticamente dentro de la carpeta `data` en el directorio de ejecucion la primera vez que el sistema necesita guardar informacion.

Si el archivo no existe, el programa lo crea en modo lectura/escritura.

## Compilacion y ejecucion

El proyecto esta preparado para ejecutarse desde NetBeans o desde la linea de comandos con Java 17.

### En NetBeans

1. Abre el proyecto.
2. Verifica que la clase principal sea `src.SistemaEmpleadosV1`.
3. Ejecuta el proyecto.

### Desde linea de comandos

Si compilas manualmente, el archivo principal es:

```text
src/src/SistemaEmpleadosV1.java
```

## Notas importantes

- Este proyecto no usa base de datos.
- La persistencia depende del archivo `data/EMPLEADOS.DAT`.
- La estructura de registro fijo es parte central del ejercicio.
- Si modificas los tamanos de los campos, debes actualizar tambien `RECORD_SIZE` y los calculos de posicion.

## Posibles mejoras futuras

- Validacion mas robusta del sueldo
- Formateo numerico con dos decimales en listados
- Separacion del codigo en clases mas pequenas
- Exportacion a CSV o TXT
- Interfaz grafica

## Resumen corto

`SistemaEmpleadosV1` es una aplicacion de consola para gestionar empleados con almacenamiento binario de longitud fija. Su objetivo principal es demostrar como trabajar con registros directos, busquedas por posicion y modificaciones puntuales en archivos.
