package es.izquierdofp.tourneymanager.datos;

import es.izquierdofp.tourneymanager.modelo.Rol;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class RolDAO {

    public List<Rol> listar() {

        List<Rol> lista = new ArrayList<>();
        String sql = "select * from rol order by id";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Rol rol = new Rol();

                rol.setId(resultado.getInt("id"));
                rol.setNombre(resultado.getString("nombre"));

                lista.add(rol);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }

    public List<Rol> buscar(String texto) {

        List<Rol> lista = new ArrayList<>();
        String sql = "select * from rol where nombre like ? order by id";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, "%" + texto + "%");

            ResultSet resultado = sentencia.executeQuery();

            while (resultado.next()) {

                Rol rol = new Rol();

                rol.setId(resultado.getInt("id"));
                rol.setNombre(resultado.getString("nombre"));

                lista.add(rol);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }

    public Rol obtener(int id) {

        String sql = "select * from rol where id = ?";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            ResultSet resultado = sentencia.executeQuery();

            if (resultado.next()) {

                Rol rol = new Rol();

                rol.setId(resultado.getInt("id"));
                rol.setNombre(resultado.getString("nombre"));

                return rol;
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return null;
    }

    public int insertar(Rol rol) {

        String sql = "insert into rol (nombre) values (?)";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setString(1, rol.getNombre());

            sentencia.executeUpdate();

            ResultSet resultado = sentencia.getGeneratedKeys();

            if (resultado.next()) {

                int id = resultado.getInt(1);

                rol.setId(id);

                return id;
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return -1;
    }

    public boolean actualizar(Rol rol) {

        String sql = "update rol set nombre = ? where id = ?";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, rol.getNombre());
            sentencia.setInt(2, rol.getId());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return false;
    }

    public boolean eliminar(int id) {

        String sql = "delete from rol where id = ?";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            return sentencia.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return false;
    }

    public int contar() {

        String sql = "select count(*) from rol";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            if (resultado.next()) {
                return resultado.getInt(1);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return 0;
    }
}