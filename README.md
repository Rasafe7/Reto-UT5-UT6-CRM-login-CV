# CV Altair

Aplicación web de ejemplo para que un alumno pueda consultar sus datos personales, crear su currículum y descargarlo en PDF. Está desarrollada con Spring Boot, Thymeleaf y MySQL.

## Funciones

- Inicio y cierre de sesión de un alumno.
- Consulta de los datos personales, que en este proyecto no se editan desde el perfil.
- Creación guiada del CV por apartados: estudios, experiencia, cursos, competencias e idiomas.
- Vista previa del currículum y descarga en PDF.
- Foto de perfil cargada desde una carpeta local del proyecto.

## Tecnologías

- Java 25.
- Spring Boot 4.2.0.
- Spring MVC y Thymeleaf para las páginas web.
- Spring Data JPA e Hibernate para guardar los datos.
- MySQL y MySQL Connector/J.
- OpenPDF para generar el PDF.
- Maven.

## Requisitos

- JDK 25 instalado.
- MySQL instalado y en ejecución.
- MySQL Workbench, opcional, para ejecutar los archivos SQL mediante una interfaz gráfica.
- Conexión a Internet la primera vez que se use Maven Wrapper, para descargar Maven y las dependencias.

## Preparar MySQL

1. Abre `database/crear_base_datos.sql` en MySQL Workbench y ejecútalo. Crea la base de datos `cvthy`.
2. Abre `src/main/resources/application.properties` y adapta estas propiedades a tu instalación de MySQL:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/cvthy?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
   spring.datasource.username=TU_USUARIO
   spring.datasource.password=TU_CONTRASENA
   ```

3. Configura la ruta de la carpeta de fotos en la propiedad `app.fotos.alumnos.directorio`. Debe apuntar a la carpeta `fotos-alumnos` de tu copia del proyecto. Por ejemplo, en Windows:

   ```properties
   app.fotos.alumnos.directorio=C:/ruta/a/tu/proyecto/cv/fotos-alumnos
   ```

4. Arranca la aplicación una vez. Hibernate creará o actualizará las tablas de `cvthy` a partir de las entidades JPA (`spring.jpa.hibernate.ddl-auto=update`).
5. Si quieres cargar el alumno de ejemplo, ejecuta una sola vez `database/insertar_alumno_ejemplo.sql`, después de que Hibernate haya creado la tabla `alumnos`.

El alumno de ejemplo tiene estas credenciales:

- **Correo:** `cs26-aejemplo@colegioaltair.net`
- **Contraseña:** `1234`

La tabla de alumnos contiene datos de prueba. Puedes sustituirlos por datos ficticios propios desde MySQL Workbench.

`crear_base_datos.sql` solo crea la base vacía y `insertar_alumno_ejemplo.sql` carga el alumno de prueba; no incluyen automáticamente los demás registros de tu MySQL local. Para compartir una copia completa, expórtala desde MySQL Workbench con **Server → Data Export**, seleccionando `cvthy` y exportando estructura y datos a un archivo `.sql`. Incluye ese archivo al compartir el proyecto. Para importarlo en otro equipo, usa **Server → Data Import** y selecciona el archivo exportado.

## Ejecutar la aplicación

Abre PowerShell en la carpeta raíz del proyecto, donde están `pom.xml` y `mvnw.cmd`, y ejecuta:

```powershell
$env:JDK_JAVA_OPTIONS = "-Xshare:off"
.\mvnw.cmd spring-boot:run
```

La opción `-Xshare:off` se incluye porque en el equipo de desarrollo ha sido necesaria para evitar errores de carga de clases de Java/Maven. Si tu entorno no presenta esos errores, puedes probar directamente:

```powershell
.\mvnw.cmd spring-boot:run
```

Cuando Maven indique que Spring Boot ha arrancado, abre [http://localhost:8080]. Para detenerlo, pulsa `Ctrl + C` en PowerShell.

## Fotos de perfil

Las fotos se guardan dentro de `fotos-alumnos`, en una carpeta cuyo nombre es la clase del alumno. El nombre del archivo se obtiene de la parte del correo anterior a `@` y se admite `.jpg`, `.jpeg` o `.png`.

Para el alumno de ejemplo, coloca la foto aquí:

```text
fotos-alumnos/CSI2/cs26-aejemplo.png
```

La clase `CSI2` se guarda en la columna `curso_alumno` del registro del alumno. Si la carpeta, el curso o el nombre del archivo no coinciden, se mostrará el avatar con las iniciales.

## Estructura principal

```text
src/main/java/th/cv/
├── configuracion/   Configuración para servir fotos locales
├── controladores/   Rutas web y gestión de formularios
├── entidades/       Entidades JPA del alumno y del currículum
├── repositorios/    Acceso a datos con Spring Data JPA
└── servicios/       Lógica del CV, autenticación, fotos y PDF

src/main/resources/
├── static/          CSS e imágenes
├── templates/       Vistas Thymeleaf
└── application.properties

database/            Scripts SQL de creación y datos de ejemplo
fotos-alumnos/       Fotografías locales organizadas por clase
```

## Notas

- Las tablas se generan o actualizan al arrancar la aplicación; no hay que crearlas una a una a mano.
- El alumno de ejemplo debe insertarse después del primer arranque, porque el script requiere que Hibernate haya creado la tabla `alumnos`.
- La base de datos MySQL y las fotos son recursos locales: al copiar el código a otro ordenador también hay que preparar la base de datos, revisar `application.properties` y copiar las fotos necesarias.
- `spring.thymeleaf.cache=false` facilita ver los cambios en las plantillas mientras se desarrolla.
