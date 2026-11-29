package es.izquierdofp.tourneymanager.datos;

import es.izquierdofp.tourneymanager.modelo.Jugador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JugadorDAO {

    public List<Jugador> listar() {

        List<Jugador> lista = new ArrayList<>();
        String sql = "select * from jugador order by equipo_id, nick";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Jugador jugador = new Jugador();

                jugador.setId(resultado.getInt("id"));
                jugador.setEquipoId(resultado.getInt("equipo_id"));
                jugador.setRolId(resultado.getInt("rol_id"));
                jugador.setNick(resultado.getString("nick"));
                jugador.setNombre(resultado.getString("nombre"));
                jugador.setEdad(resultado.getInt("edad"));

                lista.add(jugador);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }

    public List<Jugador> buscar(String texto) {

        List<Jugador> lista = new ArrayList<>();

        String sql = "select * from jugador where nick like ? or nombre like ? order by equipo_id, nick";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, "%" + texto + "%");
            sentencia.setString(2, "%" + texto + "%");

            ResultSet resultado = sentencia.executeQuery();

            while (resultado.next()) {

                Jugador jugador = new Jugador();

                jugador.setId(resultado.getInt("id"));
                jugador.setEquipoId(resultado.getInt("equipo_id"));
                jugador.setRolId(resultado.getInt("rol_id"));
                jugador.setNick(resultado.getString("nick"));
                jugador.setNombre(resultado.getString("nombre"));
                jugador.setEdad(resultado.getInt("edad"));

                lista.add(jugador);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }

    public Jugador obtener(int id) {

        String sql = "select * from jugador where id = ?";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            ResultSet resultado = sentencia.executeQuery();

            if (resultado.next()) {

                Jugador jugador = new Jugador();

                jugador.setId(resultado.getInt("id"));
                jugador.setEquipoId(resultado.getInt("equipo_id"));
                jugador.setRolId(resultado.getInt("rol_id"));
                jugador.setNick(resultado.getString("nick"));
                jugador.setNombre(resultado.getString("nombre"));
                jugador.setEdad(resultado.getInt("edad"));

                return jugador;
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return null;
    }

    public int insertar(Jugador jugador) {

        if (listarPorEquipo(jugador.getEquipoId()).size() >= 7) {
            return -1;
        }

        String sql = "insert into jugador (equipo_id, rol_id, nick, nombre, edad) values (?, ?, ?, ?, ?)";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setInt(1, jugador.getEquipoId());
            sentencia.setInt(2, jugador.getRolId());
            sentencia.setString(3, jugador.getNick());
            sentencia.setString(4, jugador.getNombre());
            sentencia.setInt(5, jugador.getEdad());

            sentencia.executeUpdate();

            ResultSet resultado = sentencia.getGeneratedKeys();

            if (resultado.next()) {

                int id = resultado.getInt(1);

                jugador.setId(id);

                return id;
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return -1;
    }

    public boolean actualizar(Jugador jugador) {

        Jugador anterior = obtener(jugador.getId());

        if (anterior == null) {
            return false;
        }

        if (anterior.getEquipoId() != jugador.getEquipoId()) {

            if (listarPorEquipo(jugador.getEquipoId()).size() >= 7) {
                return false;
            }
        }

        String sql = "update jugador set equipo_id = ?, rol_id = ?, nick = ?, nombre = ?, edad = ? where id = ?";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, jugador.getEquipoId());
            sentencia.setInt(2, jugador.getRolId());
            sentencia.setString(3, jugador.getNick());
            sentencia.setString(4, jugador.getNombre());
            sentencia.setInt(5, jugador.getEdad());
            sentencia.setInt(6, jugador.getId());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return false;
    }

    public boolean eliminar(int id) {

        String sql = "delete from jugador where id = ?";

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

        String sql = "select count(*) from jugador";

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

    public List<Jugador> listarPorEquipo(int equipoId) {

        List<Jugador> lista = new ArrayList<>();

        String sql = "select * from jugador where equipo_id = ? order by nick";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, equipoId);

            ResultSet resultado = sentencia.executeQuery();

            while (resultado.next()) {

                Jugador jugador = new Jugador();

                jugador.setId(resultado.getInt("id"));
                jugador.setEquipoId(resultado.getInt("equipo_id"));
                jugador.setRolId(resultado.getInt("rol_id"));
                jugador.setNick(resultado.getString("nick"));
                jugador.setNombre(resultado.getString("nombre"));
                jugador.setEdad(resultado.getInt("edad"));

                lista.add(jugador);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }
}