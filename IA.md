\# Uso de IA en TourneyManager



Herramienta utilizada: ChatGPT.

Autores del proyecto: Othman y Hugo.



\## 1. Creación del Fat JAR



Necesidad: generar un JAR que incluya todas las dependencias.



Consulta resumida: cómo generar un JAR ejecutable con todas

las librerías desde NetBeans.



Código añadido en build.xml:



<target name="-post-jar">

&#x20;   <jar destfile="${dist.dir}/TourneyManager-1.0.jar"

&#x20;        duplicate="preserve">

&#x20;       <manifest>

&#x20;           <attribute name="Main-Class" value="VentanaPrincipal"/>

&#x20;       </manifest>

&#x20;       <fileset dir="${build.classes.dir}"/>

&#x20;       <zipgroupfileset dir="lib" includes="\*.jar"/>

&#x20;   </jar>

</target>



Explicación:



\-post-jar: se ejecuta después de generar el JAR.

destfile: indica el nombre y destino del nuevo JAR.

duplicate: evita añadir entradas duplicadas.

Main-Class: indica la clase principal.

fileset: incluye las clases compiladas.

zipgroupfileset: incluye las librerías del proyecto.



Comprobación: copiamos el JAR a otra carpeta y lo

ejecutamos. La aplicación funcionó correctamente.



\## 2. Configuración del JDK 21



Problema: NetBeans intentaba utilizar una ruta de Java

que no existía en el ordenador de clase.



Consulta resumida: cómo solucionar el error de compilación.



Solución en private.properties:



platforms.JDK\_21.home=C:/Program Files/Java/jdk-21.0.11



Explicación: se cambió la ruta del JDK porque en casa

teníamos la versión 21.0.12 y en clase la 21.0.11.



Comprobación: Clean and Build terminó correctamente.



\## 3. Librerías del proyecto



Problema: las librerías utilizaban rutas absolutas

de otro ordenador.



Solución: utilizar las librerías de la carpeta lib.



lib/flatlaf-3.7.2.jar

lib/sqlite-jdbc-3.51.1.0.jar



Explicación: las rutas relativas permiten utilizar

el proyecto desde diferentes ordenadores.



Comprobación: el proyecto compiló correctamente.



\## 4. Creación del paquete con jpackage



Consulta resumida: cómo crear una aplicación ejecutable

que incluya Java.



Comando utilizado:



"C:\\Program Files\\Java\\jdk-21.0.11\\bin\\jpackage.exe" --type app-image --name TourneyManager --input entradaJAR --dest instalador --main-jar TourneyManager-1.0.jar --main-class VentanaPrincipal --app-version 1.0.0 --vendor "Othman y Hugo" --icon TourneyManager.ico



Explicación:



\--type app-image: genera el paquete de la aplicación.

\--name: nombre de la aplicación.

\--input: carpeta donde se encuentra el JAR.

\--dest: carpeta donde se genera el paquete.

\--main-jar: archivo JAR principal.

\--main-class: clase que inicia la aplicación.

\--app-version: versión de la aplicación.

\--vendor: autores de la aplicación.

\--icon: icono del ejecutable.



Comprobación: ejecutamos TourneyManager.exe y

la aplicación se abrió correctamente.



\## 5. Error durante la ejecución de jpackage



Problema: la carpeta de destino estaba dentro de

la carpeta de entrada. Esto provocó la creación

repetida de carpetas y una ruta demasiado larga.



Solución:



mkdir entradaJAR

copy "dist\\TourneyManager-1.0.jar" "entradaJAR\\"



Explicación: se utilizaron dos carpetas independientes,

entradaJAR para la entrada e instalador para la salida.



Comprobación: jpackage generó correctamente el paquete.



\## 6. Creación del instalador con Inno Setup



Consulta resumida: cómo crear un instalador de Windows

a partir del paquete generado con jpackage.



Se utilizó Inno Setup y se guardó su configuración

en el archivo installer.iss del repositorio.



Configuración utilizada:



\#define MyAppName "TourneyManager"

\#define MyAppVersion "1.0.0"

\#define MyAppPublisher "Othman y Hugo"

\#define MyAppURL "https://github.com/HugoMoura88/ProyectoHugoOthman"

\#define MyAppExeName "TourneyManager.exe"

\#define DoubleAmp(Value) StringChange(Value, "\&", "\&\&")

\#define EscapeConstArgument(Value) StringChange(StringChange(StringChange(Value, "%", "%25"), ",", "%2c"), "}", "%7d")



\[Setup]

AppId={{CE59E94E-30C1-4066-B390-89EEA57EE8D7}

AppName={#MyAppName}

AppVersion={#MyAppVersion}

AppPublisher={#MyAppPublisher}

AppPublisherURL={#MyAppURL}

AppSupportURL={#MyAppURL}

AppUpdatesURL={#MyAppURL}

DefaultDirName={autopf}\\{#MyAppName}

UninstallDisplayIcon={app}\\{#MyAppExeName}

ArchitecturesAllowed=x64compatible

ArchitecturesInstallIn64BitMode=x64compatible

DisableProgramGroupPage=yes

OutputDir=distribucion

OutputBaseFilename=TourneyManager-Setup-1.0.0

SetupIconFile=TourneyManager.ico

SolidCompression=yes

WizardStyle=modern dark



\[Languages]

Name: "english"; MessagesFile: "compiler:Default.isl"

Name: "spanish"; MessagesFile: "compiler:Languages\\Spanish.isl"



\[Tasks]

Name: "desktopicon"; Description: "{cm:CreateDesktopIcon}"; GroupDescription: "{cm:AdditionalIcons}"; Flags: unchecked



\[Files]

Source: "instalador\\TourneyManager\\\*"; DestDir: "{app}"; Flags: ignoreversion recursesubdirs createallsubdirs



\[Icons]

Name: "{autoprograms}\\{#MyAppName}"; Filename: "{app}\\{#MyAppExeName}"

Name: "{autodesktop}\\{#MyAppName}"; Filename: "{app}\\{#MyAppExeName}"; Tasks: desktopicon



\[Run]

Filename: "{app}\\{#MyAppExeName}"; Description: "{cm:LaunchProgram,{#DoubleAmp(MyAppName)}}"; Flags: nowait postinstall skipifsilent



Explicación:



Setup: contiene la configuración general del instalador.

AppId: identifica la aplicación.

AppName: nombre de la aplicación.

AppVersion: versión.

AppPublisher: autores.

DefaultDirName: carpeta de instalación.

OutputDir: carpeta donde se genera el instalador.

OutputBaseFilename: nombre del instalador.

SetupIconFile: icono del instalador.

ArchitecturesAllowed: arquitecturas compatibles.

SolidCompression: comprime los archivos.

WizardStyle: apariencia del asistente.

Languages: idiomas disponibles.

Tasks: permite crear un acceso directo en el escritorio.

Files: copia los archivos y subcarpetas de la aplicación.

Icons: crea los accesos directos.

Run: permite ejecutar la aplicación al terminar.



Comprobación: instalamos TourneyManager y comprobamos

que aparecía en el menú Inicio y en las aplicaciones

instaladas de Windows.



\## 7. Error al actualizar el ejecutable



Problema: no se podía eliminar la carpeta anterior

porque el ejecutable estaba abierto.



Comandos utilizados:



taskkill /F /IM TourneyManager.exe

rmdir /s /q instalador\\TourneyManager



Explicación: el primer comando cierra el proceso y

el segundo elimina la carpeta del paquete anterior.



Comprobación: se pudo generar el nuevo paquete.



\## 8. Ubicación de la base de datos



Consulta resumida: cómo guardar la base de datos

fuera de la carpeta de instalación.



Código utilizado:



System.getProperty("user.home") + "/.tourneymanager/tourneymanager.db"



Explicación: user.home obtiene la carpeta del usuario.

De esta manera, la base de datos se guarda fuera de

Program Files.



Comprobación: la aplicación mostró los datos de

la base de datos al ejecutarse.



\## 9. Creación del icono



Se utilizó ChatGPT para generar un icono relacionado

con los videojuegos y los torneos.



La imagen se convirtió al formato ICO con tamaños

de 16, 32, 48, 64, 128 y 256 píxeles.



Archivo utilizado: TourneyManager.ico.



Comprobación: el icono apareció en el ejecutable,

el instalador y el menú Inicio.



\## 10. Configuración de Git



Se recibió ayuda para realizar commits, actualizar

el repositorio y solucionar conflictos.



También se añadieron al archivo .gitignore las

carpetas generadas durante el empaquetado:



/distribucion/

/entradaJAR/

/instalador/



Explicación: estas carpetas contienen archivos

generados que no es necesario subir al repositorio.



\## 11. Otros usos de IA



Se recibió asistencia para generar, explicar y

corregir código relacionado con:



\- DatabaseManager.

\- Clases del modelo.

\- Clases DAO.

\- Consultas SQL.

\- EstadisticasDAO.

\- Validaciones y reglas de negocio.

\- Formularios JDialog.

\- Gestión de equipos, jugadores, torneos e inscripciones.

\- Gestión de catálogos.

\- Conexión de los formularios con la ventana principal.

\- Corrección de posiciones nulas en las inscripciones.

\- Preparación del README.



Se declaran estos usos para dejar constancia de la

asistencia recibida, diferenciándola del trabajo,

las configuraciones y las pruebas realizadas por

los autores.

