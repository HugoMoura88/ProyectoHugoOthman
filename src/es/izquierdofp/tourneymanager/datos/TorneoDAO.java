package es.izquierdofp.tourneymanager.datos;

import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TorneoDAO {

    public List<Torneo> listar() {

        List<Torneo> lista = new ArrayList<>();
        String sql = "select * from torneo order by fecha";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Torneo torneo = new Torneo();

                torneo.setId(resultado.getInt("id"));
                torneo.setNombre(resultado.getString("nombre"));
                torneo.setJuegoId(resultado.getInt("juego_id"));
                torneo.setFecha(resultado.getString("fecha"));
                torneo.setPremio(resultado.getDouble("premio"));
                torneo.setOnline(resultado.getBoolean("online"));

                lista.add(torneo);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }

    public List<Torneo> buscar(String texto) {

        List<Torneo> lista = new ArrayList<>();

        String sql = "select * from torneo where nombre like ? order by fecha";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, "%" + texto + "%");

            ResultSet resultado = sentencia.executeQuery();

            while (resultado.next()) {

                Torneo torneo = new Torneo();

                torneo.setId(resultado.getInt("id"));
                torneo.setNombre(resultado.getString("nombre"));
                torneo.setJuegoId(resultado.getInt("juego_id"));
                torneo.setFecha(resultado.getString("fecha"));
                torneo.setPremio(resultado.getDouble("premio"));
                torneo.setOnline(resultado.getBoolean("online"));

                lista.add(torneo);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }

    public Torneo obtener(int id) {

        String sql = "select * from torneo where id = ?";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            ResultSet resultado = sentencia.executeQuery();

            if (resultado.next()) {

                Torneo torneo = new Torneo();

                torneo.setId(resultado.getInt("id"));
                torneo.setNombre(resultado.getString("nombre"));
                torneo.setJuegoId(resultado.getInt("juego_id"));
                torneo.setFecha(resultado.getString("fecha"));
                torneo.setPremio(resultado.getDouble("premio"));
                torneo.setOnline(resultado.getBoolean("online"));

                return torneo;
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return null;
    }

    public int insertar(Torneo torneo) {

        String sql = "insert into torneo (nombre, juego_id, fecha, premio, online) values (?, ?, ?, ?, ?)";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setString(1, torneo.getNombre());
            sentencia.setInt(2, torneo.getJuegoId());
            sentencia.setString(3, torneo.getFecha());
            sentencia.setDouble(4, torneo.getPremio());
            sentencia.setBoolean(5, torneo.isOnline());

            sentencia.executeUpdate();

            ResultSet resultado = sentencia.getGeneratedKeys();

            if (resultado.next()) {

                int id = resultado.getInt(1);

                torneo.setId(id);

                return id;
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return -1;
    }

    public boolean actualizar(Torneo torneo) {

        String sql = "update torneo set nombre = ?, juego_id = ?, fecha = ?, premio = ?, online = ? where id = ?";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, torneo.getNombre());
            sentencia.setInt(2, torneo.getJuegoId());
            sentencia.setString(3, torneo.getFecha());
            sentencia.setDouble(4, torneo.getPremio());
            sentencia.setBoolean(5, torneo.isOnline());
            sentencia.setInt(6, torneo.getId());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return false;
    }

    public boolean eliminar(int id) {

        String sql = "delete from torneo where id = ?";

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

        String sql = "select count(*) from torneo";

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