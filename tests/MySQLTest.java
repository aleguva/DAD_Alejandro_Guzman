/*
 * Pruebas de MySQL.validarUsuario ante errores habituales al escribir el usuario.
 * Necesitan un servidor MySQL en localhost con la base de datos employees y el
 * usuario dad (los valores por defecto del componente).
 * El usuario válido es Georgi Facello: nombre en first_name y apellido en last_name.
 */
import java.sql.SQLException;
import loginapp.MySQL;
import org.junit.Test;
import static org.junit.Assert.*;

public class MySQLTest {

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
        assertFalse(MySQL.verificarConexion("localhost", "3306", "employees", "employees", "dad", "clave_mala"));
    }
}
