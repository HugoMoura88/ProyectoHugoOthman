\# Uso de IA en la distribución



\## 1. Creación del Fat JAR



Necesidad: generar un JAR que incluya todas las librerías.



Pregunta realizada:



Código utilizado: objetivo -post-jar del archivo build.xml.



Explicación:



Comprobación: ejecutamos el JAR desde otra carpeta y la aplicación se abrió correctamente.



\## 2. Configuración de Java 21



Problema: NetBeans no encontraba la ruta correcta del JDK.



Pregunta realizada:



Solución utilizada:



```properties

platforms.JDK\_21.home=C:/Program Files/Java/jdk-21.0.11

```



Explicación:



Comprobación: realizamos Clean and Build correctamente.



\## 3. Creación del paquete con jpackage



Necesidad: ejecutar la aplicación sin instalar Java previamente.



Pregunta realizada:



Comando utilizado:



```cmd

"C:\\Program Files\\Java\\jdk-21.0.11\\bin\\jpackage.exe" --type app-image --name TourneyManager --input entradaJAR --dest instalador --main-jar TourneyManager-1.0.jar --main-class VentanaPrincipal --app-version 1.0.0 --vendor "Othman y Hugo" --icon TourneyManager.ico

```



Explicación:



Comprobación: ejecutamos TourneyManager.exe y se abrió correctamente.



\## 4. Inno Setup



Necesidad: crear un instalador para Windows.



Pregunta realizada:



Configuración utilizada: archivo installer.iss del repositorio.



Explicación:



Comprobación: instalamos la aplicación y comprobamos que aparecía en el menú Inicio y en las aplicaciones instaladas de Windows.

