# loginapp

## Descripción

Componente JavaFX que muestra una ventana de login y valida al usuario contra una tabla de una base de datos MySQL, local o remota. Está dirigido a desarrolladores que quieran añadir un login a una aplicación JavaFX sin escribir la interfaz ni la consulta.

La ventana incluye el botón **Configurar conexión**, donde se indican el host, el puerto, la base de datos, la tabla, el usuario y la contraseña de MySQL. No hace falta modificar el código. Los datos se guardan para las siguientes sesiones (la contraseña, sin cifrar, en las preferencias de Java del usuario). Valores por defecto: `localhost`, `3306`, `employees`, tabla `employees` y usuario `dad`.

El usuario escrito se compara con la columna `first_name` y la contraseña con la columna `last_name` de la tabla configurada.

## Contenido

- `loginapp.jar`: clases, ficheros `.fxml` y código fuente.
- `lib/`: conector MySQL.
- `LoginDemo.java`: ejemplo de integración.
- `doc/`: documentación Javadoc (abrir `doc/index.html`).
- `tests/`: código fuente de los tests.

## Dependencias

- JDK 21 o superior (compilado con `--release 21`).
- JavaFX SDK 21 o superior, módulos `javafx.controls` y `javafx.fxml`.
- MySQL Connector/J 26.7.0 (`lib/mysql-connector-j-26.7.0.jar`).
- Servidor MySQL con la base de datos y la tabla a usar. La tabla debe tener las columnas `first_name` y `last_name`.

## Uso

1. Añadir `loginapp.jar` y `lib/mysql-connector-j-26.7.0.jar` al classpath de la aplicación.
2. Añadir los módulos `javafx.controls` y `javafx.fxml` al arrancar (`--add-modules`).
3. Importar `loginapp.Login`, escuchar la propiedad `Login.isValidated` y abrir la ventana:

```java
Login.isValidated.addListener((observable, anterior, nuevo) -> {
    if (nuevo) {
        // el usuario es válido: abrir la ventana de la aplicación
        Login.login_stage.close();
    }
});
new Login().login();
```

Interfaz pública:

- `new Login().login()`: abre la ventana de login. Lanza `IOException` si no se puede cargar `LoginView.fxml`.
- `Login.isValidated`: `BooleanProperty` que pasa a `true` cuando el login es correcto. `login()` la vuelve a poner a `false` en cada llamada.
- `Login.login_stage`: `Stage` de la ventana de login, para cerrarla al validar.

## Ejemplo

`LoginDemo.java` abre el login y, al validar, muestra una ventana de bienvenida. Desde la carpeta del repositorio (`<fx>` es la carpeta `lib` del SDK de JavaFX):

```
java --module-path <fx> --add-modules javafx.controls,javafx.fxml \
     -cp .:loginapp.jar:lib/mysql-connector-j-26.7.0.jar LoginDemo.java
```

En Windows, el separador del classpath es `;` en lugar de `:`.

## Documentación

Javadoc de las clases en `doc/index.html`.

## Tests

`tests/MySQLTest.java` prueba la validación del usuario ante errores habituales al escribirlo: nombre o contraseña incorrectos, campos vacíos, valores intercambiados y comilla simple.

- Librerías: JUnit 4.13.2 y Hamcrest 1.3 (descargables de Maven Central). Los dos `.jar` se dejan en la carpeta del repositorio.
- Requisitos: acceso al MySQL configurado (por defecto `localhost`, `employees`, usuario `dad`). Sin conexión, los tests se omiten.

```
javac -cp loginapp.jar:lib/mysql-connector-j-26.7.0.jar:junit-4.13.2.jar:hamcrest-core-1.3.jar -d out tests/MySQLTest.java
java -cp out:loginapp.jar:lib/mysql-connector-j-26.7.0.jar:junit-4.13.2.jar:hamcrest-core-1.3.jar org.junit.runner.JUnitCore MySQLTest
```
