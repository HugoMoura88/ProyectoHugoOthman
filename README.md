# 

# \## 1. Temática y autores

# Temática: TourneyManager - Gestión de torneos de eSports



\### Autores



\- Othman - \[Xoth-manX](https://github.com/Xoth-manX)

\- Hugo - \[HugoMoura88](https://github.com/HugoMoura88)



# \## 2. Capturas de la aplicación

# ![Captura de instalación](capturas/captura1.png)

![Aplicaciones instaladas](capturas/aplicaciones_Instaladas.png)
## 2. Capturas de la aplicación

### Tema claro

![Tema claro](capturas/tema_claro.png)

### Tema oscuro

![Tema oscuro](capturas/tema_oscuro.png)

### Añadir equipo

![Añadir equipo](capturas/añadirEquipo.png)

### Editar equipo

![Editar equipo](capturas/editarEquipo.png)

### Añadir jugador

![Añadir jugador](capturas/añadirJugador.png)

### Añadir torneo

![Añadir torneo](capturas/añadirTorneo.png)

### Editar torneo

![Editar torneo](capturas/editarTorneo.png)

### Añadir inscripción

![Añadir inscripción](capturas/añadirInscripciones.png)

### Editar inscripción

![Editar inscripción](capturas/editarInscripcion.png)

### Gestión de catálogos

![Catálogos](capturas/edicionCatalogo.png)
# \## 3. Requisitos del sistema
### Instalador de Windows

- Windows 10 o 11 de 64 bits.
- No necesita tener Java instalado.
- Incluye su propio entorno de ejecución Java.

### Archivo JAR

- Java 21 instalado.
- Las librerías necesarias están incluidas en el JAR.
# 

# \## 4. Instalación paso a paso
### Instalación mediante EXE

1. Descargar TourneyManager-Setup-1.0.0.exe.
2. Ejecutar el instalador.
3. Seleccionar el idioma.
4. Seguir los pasos del asistente de instalación.
5. Pulsar Instalar.
6. Finalizar la instalación.
7. Abrir TourneyManager desde el menú Inicio.

![Menú Inicio](capturas/captura1.png)
![Asistente de instalación](capturas/asistente_instalacion.png)
![Instalación completada](capturas/instalacion_completada.png)
![Aplicación instalada](capturas/aplicacion_instalada.png)
![Aplicaciones instaladas](capturas/aplicaciones_Instaladas.png)

### Ejecución mediante JAR

1. Tener Java 21 instalado.
2. Descargar TourneyManager-1.0.jar.
3. Abrir una terminal en la carpeta del archivo.
4. Ejecutar el siguiente comando:
```bash
java -jar TourneyManager-1.0.jar
```
![Ejecución del JAR](capturas/ejecucion_jar.png)
# 

# \## 5. Uso rápido
Al abrir la aplicación podemos gestionar los equipos, jugadores, torneos e inscripciones con los botones de añadir, editar y eliminar.
Para ver los jugadores hay que seleccionar primero un equipo.
También podemos buscar datos, gestionar los catálogos de juegos y roles, exportar datos y cambiar entre el tema claro y oscuro.
Desde el menú Ayuda podemos consultar la ayuda de la aplicación.
# 

# \## 6. Configuración y administración
### Base de datos

La base de datos se guarda en la carpeta personal
del usuario, dentro de la carpeta .tourneymanager.
El archivo se llama tourneymanager.db.
La base de datos se guarda en la carpeta personal del usuario.
Ruta: `%USERPROFILE%\.tourneymanager\tourneymanager.db`
### Copia de seguridad

Cerrar la aplicación y copiar el archivo tourneymanager.db
a otra carpeta para guardar los datos.

### Restaurar los datos

Cerrar la aplicación y sustituir el archivo de la base
de datos por la copia de seguridad.
# 

# \## 7. Métodos de empaquetado
| Método | Qué es | Ventajas | Inconvenientes | Cuándo usarlo |
|---|---|---|---|---|
| JAR normal | Archivo que contiene el programa Java | Ocupa poco espacio | Necesita Java y las librerías externas | Para proyectos sencillos |
| Fat JAR | Archivo JAR que incluye todas las librerías | Tenemos todo en un solo archivo | Necesita Java instalado y ocupa más espacio | Para distribuir aplicaciones Java |
| jpackage | Herramienta de Java para empaquetar aplicaciones | Permite incluir Java en el paquete | Depende del sistema operativo | Para distribuir aplicaciones sin instalar Java |
| Inno Setup | Herramienta para crear instaladores de Windows | Permite instalar, desinstalar y crear accesos directos | Solo sirve para Windows | Para crear instaladores de programas |

### Métodos utilizados en nuestro proyecto

En nuestro proyecto hemos utilizado Fat JAR para tener el programa y todas las librerías en un solo archivo.

Después hemos utilizado jpackage para generar la aplicación con Java incluido.

Por último, hemos utilizado Inno Setup para crear el instalador de Windows, añadir el icono, crear accesos directos y permitir la desinstalación del programa.
# 

# \## 8. Estructura del paquete
Esta es la estructura del paquete que hemos generado con jpackage.

## 8. Estructura del paquete

Esta es la estructura que hemos generado con jpackage.

```text
TourneyManager/
├── TourneyManager.exe
├── app/
│   ├── .jpackage.xml
│   ├── TourneyManager-1.0.jar
│   └── TourneyManager.cfg
└── runtime/
    ├── bin/
    ├── conf/
    ├── legal/
    ├── lib/
    └── release
```

- TourneyManager.exe: ejecutable para abrir la aplicación.
- app: contiene el JAR y los archivos de configuración.
- runtime: contiene Java para poder ejecutar la aplicación sin instalarlo previamente.

Al instalar el programa, estos archivos se copian por defecto en la carpeta C:\Program Files\TourneyManager.