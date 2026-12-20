/*
 * Pruebas de MySQL.validarUsuario ante errores habituales al escribir el usuario.
 * Usan los datos de conexión guardados desde "Configurar conexión" (por defecto
 * localhost, employees, usuario dad). Si no hay conexión, se omiten.
 * El usuario válido es Georgi Facello: nombre en first_name y apellido en last_name.
 */
import java.sql.Connection;
import java.sql.SQLException;
import loginapp.MySQL;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import static org.junit.Assume.assumeNoException;

public class MySQLTest {

    // Sin base de datos no hay nada que probar: se omiten en vez de dar error
    @BeforeClass
    public static void comprobarConexion() {
        try (Connection conn = MySQL.connect()) {
            // Solo interesa saber que se puede abrir
        } catch (SQLException e) {
            assumeNoException("No hay conexión con la base de datos", e);
        }
    }

    @Test
    public void usuarioCorrecto() throws SQLException {
        assertTrue(MySQL.validarUsuario("Georgi", "Facello"));
    }

    @Test
    public void usuarioEscritoMal() throws SQLException {
        // Falta la última letra del nombre
        assertFalse(MySQL.validarUsuario("Georg", "Facello"));
    }

    @Test
    public void contrasenaEscritaMal() throws SQLException {
        // Falta una letra del apellido
        assertFalse(MySQL.validarUsuario("Georgi", "Facelo"));
    }

    @Test
    public void usuarioVacio() throws SQLException {
        assertFalse(MySQL.validarUsuario("", "Facello"));
    }

    @Test
    public void usuarioYContrasenaIntercambiados() throws SQLException {
        assertFalse(MySQL.validarUsuario("Facello", "Georgi"));
    }

    @Test
    public void usuarioConComillaSimple() throws SQLException {
        // Un carácter raro no debe romper la consulta: simplemente no valida
        assertFalse(MySQL.validarUsuario("Georgi'", "Facello"));
    }

    @Test
    public void contrasenaDeBaseDeDatosIncorrecta() {
        // verificarConexion comprueba unos datos de conexión sin guardarlos
        assertFalse(MySQL.verificarConexion(MySQL.getHost(), MySQL.getPort(), MySQL.getDatabase(),
                MySQL.getTable(), MySQL.getUser(), "clave_mala"));
    }
}
