# 📖 GUÍA RÁPIDA DEL PROYECTO: BACKUP Y RESTAURACIÓN DE BD EN JAVA Y POSTGRESQL 🔄
Este proyecto es una aplicación de escritorio simple construida con **Java Swing** para realizar operaciones de **backup** y
**restauración** de una base de datos **PostgreSQL**. La herramienta se comunica directamente con los comandos del sistema 
**pg_dump** y **psql** para ejecutar estas tareas de manera segura y eficiente.

El objetivo es demostrar cómo automatizar y encapsular procesos de administración de bases de datos desde una aplicación 
Java de escritorio, manejando la comunicación entre la aplicación y el sistema operativo de forma robusta.

_Autor: Saul Echeverri_   
_Edición: 2025_

<img src="img/interfaz.png" width="300px" alt="Portada del Proyecto">

## Comenzando 🚀
Este proyecto es una aplicación **Java Swing** que facilita las operaciones de backup y restauración de una base de datos
**PostgreSQL**.

Diseñado con fines educativos para practicar la creación de interfaces gráficas con **Java**, la ejecución de comandos del 
sistema desde código Java, y el manejo de errores y excepciones en aplicaciones de escritorio.

Se basa en el curso de **Java y MySQL** de **La Tecnologia Avanza de Cristian** publicado en la plataforma de Youtube

Este repositorio es de carácter **Educativo** con fines de estudio sobre la iniciación del lenguaje **java** y aprendizaje 
de la **integración con bases de datos con SQL**.

---
## 1. REQUISITOS DEL SISTEMA ⚙️
Para ejecutar este proyecto, necesitas tener instalados los siguientes componentes:

### Instalación 🔧

A continuación, se describen los pasos para configurar y ejecutar este proyecto Java en tu entorno de desarrollo.

#### Requisitos Previos
Antes de comenzar, asegúrate de tener los siguientes requisitos previos en tu sistema:

- **IntelliJ IDEA** (u otro IDE compatible con Java)
- **Conexión a Internet** para descargar dependencias vía Maven
- **Java Development Kit (JDK):** Debes tener instalado Java Development Kit (JDK) en tu sistema. Este proyecto requiere
  JDK 17 o una versión superior. Puedes descargar y configurar JDK desde el sitio oficial de [Oracle](https://www.oracle.com/java/technologies/javase-downloads.html) o [OpenJDK](https://adoptopenjdk.net/).
- **Maven**: Gestor de dependencias que se utilizó para administrar las bibliotecas y las dependencias del proyecto.
    Puedes encontrar más información sobre Maven en [https://maven.apache.org/](https://maven.apache.org/).



  Para verificar si Java está instalado, puedes abrir una terminal y ejecutar el siguiente comando:

   ```shell
   java -version
   ```

- **PostgreSQL**: Asegúrate de tener PostgreSQL instalado en tu sistema. Puedes obtener más información en su [sitio oficial](https://www.postgresql.org/download/).
- **Driver JDBC para PostgreSQL**: La dependencia necesaria para que la aplicación Java se conecte a la base de datos.
  Si usas Maven, asegúrate de tener la siguiente dependencia en tu pom.xml:

    ```xml
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
        <version>42.5.4</version>
    </dependency>
    ```
- **Git**: instalalo en su sitio oficial [Git](https://git-scm.com/) si deseas clonar el repositorio.


#### Clonar el Repositorio

Para comenzar, clona este repositorio en tu máquina local usando Git:

```shell
git clone https://github.com/saulolo/java-bd-backup-exercise.git
```

## Despliegue 📦

En esta sección, se proporcionan instrucciones y notas adicionales sobre cómo llevar tu proyecto a un entorno de
producción o cómo desplegarlo para su uso.

### Despliegue Local 🏠

Si deseas ejecutar tu proyecto en tu propio entorno local para pruebas o desarrollo, sigue estos pasos generales:

1. **Configura PostgreSQLs**: Asegúrate de tener una base de datos PostgreSQL funcionando. Crea una base de datos con
   el nombre `bd_person_la_tec_avanz` con una tabla `registros(id integer, usuario varchar, contrasena varchar)`

2. **Configuración de Variables de Entorno**: Asegúrate de que tu sistema tenga configuradas las variables de entorno 
JAVA_HOME y PATH para que apunten a tu instalación de JDK.

3. **Compilación y Ejecución**: Para compilar y ejecutar el proyecto localmente usando Maven ejecuta el siguiente comando:
```shell
mvn clean install
```
4. **Ejecución**: Ejecutar la clase `Main.java` que lanza la ventana con la interfaz gráfica de los botones de 
**Crear Backup** y **Crear Restore**.

El proyecto se ejecutará en tu servidor local en http://localhost:8080.

### 🧩 Script SQL para la Base de Datos

- Este proyecto incluye un archivo SQL que crea la base de datos y la tabla necesarias para el registro de usuarios.
- Tambien incluye un archivo con queries de interes.

📄 **Archivos incluido:**  
- `src/main/resources/db_sql/bd_person_la_tec_avanz.sql`
- `src/main/resources/db_sql/queries.sql`

🔧 **¿Qué hace este script?**

- Crea la base de datos `bd_person_la_tec_avanz` si no existe.
- Crea la tabla `registros` con los campos:
    - `id` (entero, clave primaria)
    - `usuario` (cadena única)
    - `contrasena` (cadena únicas)
- Añade una restricción `UNIQUE` al campo `usuario` para evitar duplicados.

📌 **Instrucciones para ejecutarlo desde DBeaver (PostgreSQL):**

1. Abre DBeaver y conéctate a tu servidor de PostgreSQL.
2. Si no existe la base de datos `bd_person_la_tec_avanz`, créala:
- Haz clic derecho sobre el servidor > **Create > Database**
- Nómbrala: `bd_person_la_tec_avanz`

3. Haz clic derecho sobre la nueva base de datos > **SQL Editor > Open SQL Script**

4. Copia y pega el contenido del archivo `bd_person_la_tec_avanz.sql` o ábrelo desde el explorador con `File > Open File`.

5. Ejecuta el script completo haciendo clic en el botón ▶️ o presionando `Ctrl + Enter`.

📝 **Ejemplo del contenido del archivo `.sql`:**

```sql
-- Crear tabla 'registros'
CREATE TABLE IF NOT EXISTS registros (
    id SERIAL PRIMARY KEY,
    usuario VARCHAR(50) UNIQUE NOT NULL,
    contrasena VARCHAR(50) NOT NULL
);
```

---
## 2. ESTRUCTURA DEL PROYECTO 🏗️
El proyecto sigue una arquitectura Model-View-Controller (MVC) básica para organizar las responsabilidades de cada clase, 
lo que facilita el mantenimiento y la escalabilidad.

```ja
java-postgresql-mybatis-connection/
├── src/
│   └── main/
│       ├── java/
│       │   └── org.education/
│       │       ├── backup/
│       │       │   └── Backup.java
│       │       ├── restore/
│       │       │   └── Restore.java
│       │       ├── view/
│       │       │   └── BackupRestoreView.java
│       │       └── Main.java
│       └── resources/
│           └── db_sql/
│               ├── bd_person_la_tec_avanz.sql
│               └── queries.sql
└── pom.xml
```

- `main`: El punto de entrada de la aplicación. Es responsable de iniciar la interfaz de usuario en 
  el hilo de Swing.
- `backup/:`
    -  `Backup.java`: Clase de utilidad que gestiona la lógica para crear una copia de seguridad. Utiliza el comando 
  `pg_dump` de PostgreSQL para generar un archivo de respaldo.
- `restore/`:
    -  `Restore.java`: Clase de utilidad que maneja la lógica para restaurar una base de datos. Utiliza el comando `psql` 
  para ejecutar el script SQL de un archivo de respaldo.
- `view`:
  -  `BackupRestoreView.java`: La capa de la vista. Contiene la interfaz de usuario Java Swing y maneja los eventos de 
  los botones Backup y Restore, mostrando el resultado del proceso.
- `resources/db_sql/`:
  -  `bd_person_la_tec_avanz.sql`: El archivo SQL de la base de datos a crear.    
  -  `queries.sql`: Alguras queris de interes, utiles para manipular la base de datos.

---
## 3. BACKUP Y RESTORE EN JAVA Y POSTGRESQL 🗃️
El proceso de backup y restauración desde una aplicación Java implica ejecutar comandos externos del sistema operativo 
para interactuar con las herramientas de línea de comandos de PostgreSQL: `pg_dump` para el **backup** y `psql` para la
**restauración**.

Esto te da un control total sobre las operaciones de administración de la base de datos, manteniendo la lógica de tu 
aplicación separada de los detalles específicos de cada herramienta

### Beneficios Clave ✅
- **Automatización de Tareas**: Permite automatizar operaciones de la base de datos como el backup diario, sin la 
necesidad de intervención manual a través de la terminal.
- **Control del Proceso**: Tienes control total sobre los argumentos de la línea de comandos (`-U`, `-d`, `-f`, etc.), lo 
que te permite personalizar las operaciones de acuerdo a tus necesidades.
- **Manejo Robusto de Errores**: Al usar `ProcessBuilder` en Java, puedes capturar los códigos de salida y los flujos de 
error de los comandos externos, lo que te permite diagnosticar y notificar al usuario sobre cualquier fallo de manera 
eficiente.
- **Seguridad**:  Se utiliza la variable de entorno `PGPASSWORD` para pasar la contraseña de la base de datos de manera 
segura, evitando que esta quede expuesta en el comando del sistema.

### Flujo de la Aplicación para la gestión de Backups y Restore con Java y PostgreSQLs 📊

```mermaid
graph TD
  subgraph View
    BackupRestoreView[BackupRestoreView.java<br>Maneja la GUI y los eventos de los botones]
  end

  subgraph Business Logic
    Backup[Backup.java<br>Lógica para el backup]
    Restore[Restore.java<br>Lógica para la restauración]
  end

  subgraph System Commands
    PgDump[pg_dump.exe<br>Herramienta de backup de PostgreSQL]
    Psql[psql.exe<br>Herramienta de restauración de PostgreSQL]
  end

subgraph Database Files
DB_Source[BD de Origen<br>bd_person_la_tec_avanz]
BackupFile[Archivo .sql<br>backupBD-clientes.sql]
DB_Target[BD de Destino<br>backup_bd_person_la_tec_avanz]
end

style View fill:#f9f,stroke:#333,stroke-width:2px
style Business  fill:#fcc,stroke:#333,stroke-width:2px
style System  fill:#cfc,stroke:#333,stroke-width:2px
style Database  fill:#ffc,stroke:#333,stroke-width:2px

BackupRestoreView -- "Clic en 'Crear Backup'" --> Backup
Backup -- "Ejecuta comando del sistema" --> PgDump
PgDump -- "Lee datos" --> DB_Source
PgDump -- "Escribe datos" --> BackupFile
BackupFile -- "Estado y Mensaje" --> Backup
Backup -- "Muestra mensaje" --> BackupRestoreView

BackupRestoreView -- "Clic en 'Crear Restore'" --> Restore
Restore -- "Ejecuta comando del sistema" --> Psql
Psql -- "Lee datos" --> BackupFile
Psql -- "Escribe datos" --> DB_Target
BackupFile -- "Estado y Mensaje" --> Restore
Restore -- "Muestra mensaje" --> BackupRestoreView
```
El flujo del proyecto es un proceso bien definido que se puede dividir en tres etapas principales: **la interfaz de 
usuario**, **la lógica de negocio** y **los comandos del sistema**. La interfaz de usuario `BackupRestoreView` es el punto de 
entrada de la aplicación, donde el usuario interactúa con la aplicación. Al hacer clic en un botón, la interfaz de 
usuario llama a la lógica de negocio correspondiente, que a su vez ejecuta los comandos del sistema necesarios para 
realizar la tarea.

### Flujo del Proceso de Backup
1. **Inicio**: El usuario abre la aplicación, que muestra la interfaz de usuario con los botones de **Crear Backup** y
   **Crear Restore**.
2. **Acción del Usuario**: El usuario hace clic en el botón **Crear Backup**.
3. **Lógica de Negocio**: La interfaz de usuario llama al método `createBackup()` de la clase `Backup`.
4. **Ejecución del Comando**: La clase `Backup` prepara y ejecuta el comando de la línea de comandos `pg_dump.exe`, 
pasando la información de la base de datos de origen y el nombre del archivo de destino. La contraseña se proporciona de 
forma segura a través de la variable de entorno `PGPASSWORD`.
5. **Proceso del Sistema**: El comando `pg_dump.exe` se conecta a la base de datos de origen, lee los datos y los escribe 
en un archivo `.sql` en la ruta especificada.
6. **Verificación**: La clase `Backup` espera a que el proceso `pg_dump.exe` termine y verifica su código de salida.
7. **Retroalimentación**: Si el código de salida es `0`, la clase Backup envía un mensaje de éxito a la interfaz de usuario. 
Si el código de salida es diferente de `0`, la clase lanza una excepción que es capturada por la interfaz de usuario, 
mostrando un mensaje de error detallado al usuario.

### Flujo del Proceso de Restauración
1. **Acción del Usuario**: El usuario hace clic en el botón `Crear Restore`.
2. **Lógica de Negocio**: La interfaz de usuario llama al método `createRestore()` de la clase `Restore`.
3. **Ejecución del Comando**: La clase `Restore` prepara y ejecuta el comando de la línea de comandos `psql.exe`, 
pasando el nombre de la base de datos de destino y el archivo `.sql` de origen. Al igual que con el backup, la contraseña 
se proporciona de forma segura a través de `PGPASSWORD`.
4. **Proceso del Sistema**: El comando `psql.exe` se conecta a la base de datos de destino y ejecuta las sentencias `SQL` 
del archivo para restaurar los datos y la estructura.
5. **Verificación**: La clase `Restore` espera a que el proceso `psql.exe` termine y verifica su código de salida.
6. **Retroalimentación**: Si el código de salida es `0`, la clase `Restore` envía un mensaje de éxito a la interfaz de 
usuario. Si el código de salida es diferente de `0`, se lanza una excepción que es capturada por la interfaz de usuario, 
mostrando un mensaje de error detallado al usuario.


### Resumen del Flujo del Proceso de Backup :
`BackupRestoreView` ➡️ `Backup` ➡️ `pg_dump.exe` ➡️ `BD de Origen` & `Archivo .sql` ➡️ `Backup` ➡️ `BackupRestoreView`

### Resumen del Flujo del Proceso de Restauración  :
`BackupRestoreView` ➡️ `Restore` ➡️ `psql.exe` ➡️ `Archivo .sql` & `BD de Destino` ➡️ `Restore` ➡️ `BackupRestoreView`

### Métodos y Clases Principales de la API de Java en el Proyecto.

| Clase                             | Principales Métodos                                                     | Descripción                                                                                                                                                             |
|:----------------------------------|:------------------------------------------------------------------------|:------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **java.lang.ProcessBuilder**      | `start()`                                                               | Inicia un proceso externo.                                                                                                                                              |
|                                   | `directory(File)`                                                       | Establece el directorio de trabajo para ese proceso.                                                                                                                    |
|                                   | `redirectErrorStream(boolean)`                                          | Fusiona los flujos de salida de error y estándar para que se puedan leer juntos..                                                                                       |
| **ojava.lang.Process**            | `waitFor()`                                                             | Espera a que el proceso externo termine su ejecución y devuelve su código de salida (`0` si tuvo éxito).                                                                |
|                                   | `getInputStream()`                                                      | Proporciona un flujo de entrada para leer la salida estándar del proceso (lo que el comando imprime en la consola).                                                     |
|                                   | `getInputStream()getInputStream()`                                      | Proporciona un flujo de entrada para leer la salida de error estándar del proceso, útil para diagnosticar fallos.                                                       |
| **java.io.BufferedReader**        | `readLine()`                                                            | Lee la salida de un proceso externo (por ejemplo, los mensajes de error de `pg_dump`).                                                                                  |
| **java.io.File**                  | `getAbsolutePath()`                                                     | Se utiliza para manejar rutas de archivos y directorios de forma independiente del sistema operativo.                                                                   |
| **javax.swing.JFrame**            | `setTitle(String)`                                                      | Establece el título que aparecerá en la barra superior de la ventana de la aplicación.                                                                                  |
|                                   | `add(Component)`                                                        | Agrega un componente (como un `JPanel` o un `JButton`) a la ventana.                                                                                                    |
|                                   | `pack()`                                                                | Redimensiona la ventana para que se ajuste a los tamaños preferidos de todos sus componentes.                                                                           |
|                                   | `setVisible(boolean)`                                                   | Hace que la ventana de la aplicación sea visible u oculta.                                                                                                              |
| **javax.swing.JButton**           | `addActionListener(ActionListener)`                                     | Representa el botón; su método principal maneja los clics.                                                                                                              |
| **javax.swing.JOptionPane**       | `showMessageDialog(parentComponent, message, title, messageType)`       | Muestra cuadros de diálogo al usuario                                                                                                                                   |
| **java.awt.event.ActionListener** | `actionPerformed(ActionEvent`                                           | Define la acción a ejecutar cuando ocurre un evento.                                                                                                                    |

---
## 4. CONTRIBUYENDO 🖇️

¡Gracias por tu interés en contribuir a este proyecto! Aquí hay algunas reglas y pautas para enviar contribuciones:

### Reglas para Enviar Solicitudes de Extracción (Pull Requests) 🔀

1. Antes de enviar una solicitud de extracción, asegúrate de que tu código esté bien probado y sea compatible con la
   rama principal.

2. Sigue un estilo de código consistente.

3. Si tu contribución agrega nuevas características, proporciona documentación clara sobre cómo utilizar esas
   características.

### Informar Problemas 🐞

Si encuentras errores o problemas en el proyecto, por favor, abre un issue para informarnos. Proporciona detalles claros
sobre el problema, incluyendo pasos para reproducirlo.

### Comunicación 💬

Me encanta escuchar tus ideas y responder tus preguntas. Siempre puedes [contactarme](https://www.linkedin.com/in/saul-echeverri-duque/) para discutir el proyecto o plantear cualquier pregunta que tengas.

¡Espero que te unas a nuestra comunidad de contribuyentes y espero tus valiosas contribuciones!

### ¿Dónde obtener ayuda? 🆘

Si tienes preguntas o necesitas ayuda durante el proceso de contribución, no dudes en [contactarme](https://www.linkedin.com/in/saul-echeverri-duque/) o abrir un issue para obtener asistencia.

¡Espero trabajar contigo en este proyecto y agradecemos tu ayuda o sugerencias para mejorarlo!


## Autor ✒️

¡Hola! Soy **Saul Echeverri Duque** 👨‍💻 , el creador y desarrollador de este proyecto. Permíteme compartir un poco sobre mi
formación y experiencia:

### Formación Académica 📚

- 🎓 Graduado en Ingeniería de Alimentos por la Universidad de Antioquia, Colombia.
- 📖 Titulado en Tecnología en Análisis y Desarrollo de Software por el SENA.

### Trayectoria Profesional 💼

- 👨‍💻 Cuento con más de tres años de experiencia laboral en el campo del desarrollo de software.
- 🌟 Durante mi trayectoria, he tenido el privilegio de trabajar en diversos proyectos tecnológicos, donde he aplicado
  mis conocimientos en programación y análisis.
- 🏢 Actualmente, formo parte de [IAS Software](https://www.ias.com.co/), una empresa de software en Medellín, Colombia,
  donde sigo creciendo profesionalmente y contribuyendo al mundo de la tecnología.

### Pasión por la Programación 🚀

- 💻 Mi viaje en el mundo de la programación comenzó en el 2021, y desde entonces, he estado inmerso en el emocionante
  universo del desarrollo de software.
- 📚 Uno de mis mayores intereses y áreas de enfoque es **Java**, y este proyecto es el resultado de mi deseo de compartir
  conocimientos y experiencias relacionadas con este lenguaje.
- 🤝 Estoy emocionado de colaborar y aprender junto a otros entusiastas de Java.

Estoy agradecido por la oportunidad de compartir este proyecto contigo y espero que te sea útil en tu propio camino de
aprendizaje y desarrollo. Si tienes alguna pregunta, sugerencia o simplemente quieres charlar sobre tecnología, no dudes
en ponerte en contacto conmigo. ¡Disfruta explorando el mundo de Java!

¡Gracias por ser parte de este proyecto! 😊


## Licencia 📄

Este proyecto se basa en el curso "Java y MySQL de La Tecnologia Avanza" de Cristian y se
desarrolla con fines educativos y de aprendizaje del lenguaje de Java. La utilización de los
ejercicios y contenido del proyecto se realiza en concordancia con los derechos de uso permitidos por el autor y su curso.

**Nota Importante**: Este proyecto no se distribuye bajo una licencia de código abierto estándar, ya que está destinado
principalmente para fines personales y educativos. Si deseas utilizar o distribuir el contenido de este proyecto más
allá de los fines educativos personales, asegúrate de obtener los permisos necesarios del autor.

Es importante respetar los derechos de autor y las restricciones legales asociadas con el contenido del cuerso en el que
se basa este proyecto.


## Expresiones de Gratitud 🎁

Quiero expresar mi más sincero agradecimiento a [Cristian](https://www.youtube.com/@latecnologiaavanza/videos),
propietario del canal "La Tecnologia Avanza", cuya obra ha sido la fuente de inspiración  y aprendizaje fundamental para
este proyecto. Su dedicación a la enseñanza y la claridad de su canal han sido invaluables para mí durante la creación
de este proyecto.

Si encuentras este proyecto útil y te gustaría expresar tu gratitud de alguna manera, aquí hay algunas opciones:

* Comenta a otros sobre este proyecto 📢: Comparte este proyecto con tus amigos, colegas o en tus redes sociales para
  que otros también puedan beneficiarse de él.

* Invita una cerveza 🍺 o un café ☕ a alguien del equipo: Siéntete libre de mostrar tu aprecio por el esfuerzo del
  autor o del único miembro del equipo (yo) comprándoles una bebida virtual.

* Da las gracias públicamente 🤓: Puedes expresar tu agradecimiento públicamente en el repositorio del proyecto, en los
  comentarios, o incluso en tu blog personal si lo deseas.

* **Dona a través de una cuenta bancaria** 💰: Si prefieres hacer una donación en efectivo o mediante transferencia
  bancaria, puedes hacerlo a la siguiente cuenta de ahorros en Bancolombia: 230-1588-1151. Tu generosidad será muy
  apreciada y contribuirá al mantenimiento y mejora de este proyecto.

¡Gracias por ser parte de este viaje de aprendizaje y desarrollo!


## Créditos 📜

Este proyecto fue desarrollado con ❤️ por [Saul Echeverri](https://github.com/saulolo) 😊.

Si tienes preguntas, comentarios o sugerencias, no dudes en ponerte en contacto conmigo:

- GitHub: [https://github.com/saulolo](https://github.com/saulolo) 🌐
- Correo Electrónico: [saulolo@gmail.com](saulolo@gmail.com) 📧
- LinkedIn: [https://www.linkedin.com/in/saul-echeverri-duque/](https://www.linkedin.com/in/saul-echeverri-duque/) 💼

---
### METADATOS DEL DOCUMENTO 📄


| Campo                    | Detalles                                                                                       |
|:-------------------------|:-----------------------------------------------------------------------------------------------|
| **Título**               | GUÍA RÁPIDA DEL PROYECTO: BACKUP Y RESTAURACIÓN DE BD EN JAVA Y POSTGRESQL                     |
| **Autor(es)**            | Saul Echeverri                                                                                 |
| **Versión**              | 1.0.0                                                                                          |
| **Fecha de Creación**    | 09 de Septiembe de 2025                                                                        |
| **Última Actualización** | 09 de Septiembe de 2025                                                                        |
| **Notas Adicionales**    | Documento base para referencia rápida del proceos de backup y restore desde Java a PostgreSQL. |

---

