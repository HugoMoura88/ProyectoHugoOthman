package es.izquierdofp.tourneymanager.datos;

import es.izquierdofp.tourneymanager.modelo.Equipo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EquipoDAO {

    public List<Equipo> listar() {

        List<Equipo> lista = new ArrayList<>();
        String sql = "select * from equipo order by nombre";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Equipo equipo = new Equipo();

                equipo.setId(resultado.getInt("id"));
                equipo.setNombre(resultado.getString("nombre"));
                equipo.setCiudad(resultado.getString("ciudad"));
                equipo.setFundacion(resultado.getInt("fundacion"));
                equipo.setLogo(resultado.getString("logo"));

                lista.add(equipo);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }

    public List<Equipo> buscar(String texto) {

        List<Equipo> lista = new ArrayList<>();

        String sql = "select * from equipo where nombre like ? or ciudad like ? order by nombre";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, "%" + texto + "%");
            sentencia.setString(2, "%" + texto + "%");

            ResultSet resultado = sentencia.executeQuery();

            while (resultado.next()) {

                Equipo equipo = new Equipo();

                equipo.setId(resultado.getInt("id"));
                equipo.setNombre(resultado.getString("nombre"));
                equipo.setCiudad(resultado.getString("ciudad"));
                equipo.setFundacion(resultado.getInt("fundacion"));
                equipo.setLogo(resultado.getString("logo"));

                lista.add(equipo);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }

    public Equipo obtener(int id) {

        String sql = "select * from equipo where id = ?";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            ResultSet resultado = sentencia.executeQuery();

            if (resultado.next()) {

                Equipo equipo = new Equipo();

                equipo.setId(resultado.getInt("id"));
                equipo.setNombre(resultado.getString("nombre"));
                equipo.setCiudad(resultado.getString("ciudad"));
                equipo.setFundacion(resultado.getInt("fundacion"));
                equipo.setLogo(resultado.getString("logo"));

                return equipo;
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return null;
    }

    public int insertar(Equipo equipo) {

        String sql = "insert into equipo (nombre, ciudad, fundacion, logo) values (?, ?, ?, ?)";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setString(1, equipo.getNombre());
            sentencia.setString(2, equipo.getCiudad());
            sentencia.setInt(3, equipo.getFundacion());
            sentencia.setString(4, equipo.getLogo());

            sentencia.executeUpdate();

            ResultSet resultado = sentencia.getGeneratedKeys();

            if (resultado.next()) {

                int id = resultado.getInt(1);

                equipo.setId(id);

                return id;
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return -1;
    }

    public boolean actualizar(Equipo equipo) {

        String sql = "update equipo set nombre = ?, ciudad = ?, fundacion = ?, logo = ? where id = ?";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, equipo.getNombre());
            sentencia.setString(2, equipo.getCiudad());
            sentencia.setInt(3, equipo.getFundacion());
            sentencia.setString(4, equipo.getLogo());
            sentencia.setInt(5, equipo.getId());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return false;
    }

    public boolean eliminar(int id) {

        String sql = "delete from equipo where id = ?";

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

        String sql = "select count(*) from equipo";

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