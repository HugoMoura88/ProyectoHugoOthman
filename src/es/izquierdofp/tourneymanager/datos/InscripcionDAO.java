package es.izquierdofp.tourneymanager.datos;

import es.izquierdofp.tourneymanager.modelo.Inscripcion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class InscripcionDAO {

    public List<Inscripcion> listar() {

        List<Inscripcion> lista = new ArrayList<>();

        String sql = "select * from inscripcion order by torneo_id, posicion nulls last";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Inscripcion inscripcion = new Inscripcion();

                inscripcion.setId(resultado.getInt("id"));
                inscripcion.setEquipoId(resultado.getInt("equipo_id"));
                inscripcion.setTorneoId(resultado.getInt("torneo_id"));

                int posicion = resultado.getInt("posicion");

                if (resultado.wasNull()) {
                    inscripcion.setPosicion(null);
                } else {
                    inscripcion.setPosicion(posicion);
                }

                lista.add(inscripcion);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }

    public Inscripcion obtener(int id) {

        String sql = "select * from inscripcion where id = ?";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            ResultSet resultado = sentencia.executeQuery();

            if (resultado.next()) {

                Inscripcion inscripcion = new Inscripcion();

                inscripcion.setId(resultado.getInt("id"));
                inscripcion.setEquipoId(resultado.getInt("equipo_id"));
                inscripcion.setTorneoId(resultado.getInt("torneo_id"));

                int posicion = resultado.getInt("posicion");

                if (resultado.wasNull()) {
                    inscripcion.setPosicion(null);
                } else {
                    inscripcion.setPosicion(posicion);
                }

                return inscripcion;
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return null;
    }

    public int insertar(Inscripcion inscripcion) {

        List<Inscripcion> lista = listarPorTorneo(inscripcion.getTorneoId());

        if (lista.size() >= 16) {
            return -1;
        }

        for (Inscripcion actual : lista) {

            if (inscripcion.getPosicion() != null &&
                inscripcion.getPosicion().equals(actual.getPosicion())) {

                return -1;
            }
        }

        String sql = "insert into inscripcion (equipo_id, torneo_id, posicion) values (?, ?, ?)";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setInt(1, inscripcion.getEquipoId());
            sentencia.setInt(2, inscripcion.getTorneoId());

            if (inscripcion.getPosicion() == null) {
                sentencia.setNull(3, Types.INTEGER);
            } else {
                sentencia.setInt(3, inscripcion.getPosicion());
            }

            sentencia.executeUpdate();

            ResultSet resultado = sentencia.getGeneratedKeys();

            if (resultado.next()) {

                int id = resultado.getInt(1);

                inscripcion.setId(id);

                return id;
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return -1;
    }

    public boolean actualizar(Inscripcion inscripcion) {

        Inscripcion anterior = obtener(inscripcion.getId());

        if (anterior == null) {
            return false;
        }

        List<Inscripcion> lista = listarPorTorneo(inscripcion.getTorneoId());

        if (anterior.getTorneoId() != inscripcion.getTorneoId()
                && lista.size() >= 16) {
            return false;
        }

        for (Inscripcion actual : lista) {

            if (actual.getId() != inscripcion.getId() &&
                inscripcion.getPosicion() != null &&
                inscripcion.getPosicion().equals(actual.getPosicion())) {

                return false;
            }
        }

        String sql = "update inscripcion set equipo_id = ?, torneo_id = ?, posicion = ? where id = ?";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, inscripcion.getEquipoId());
            sentencia.setInt(2, inscripcion.getTorneoId());

            if (inscripcion.getPosicion() == null) {
                sentencia.setNull(3, Types.INTEGER);
            } else {
                sentencia.setInt(3, inscripcion.getPosicion());
            }

            sentencia.setInt(4, inscripcion.getId());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return false;
    }

    public boolean eliminar(int id) {

        String sql = "delete from inscripcion where id = ?";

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

        String sql = "select count(*) from inscripcion";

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

    public List<Inscripcion> listarPorEquipo(int equipoId) {

        List<Inscripcion> lista = new ArrayList<>();

        String sql = "select * from inscripcion where equipo_id = ? order by torneo_id";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, equipoId);

            ResultSet resultado = sentencia.executeQuery();

            while (resultado.next()) {

                Inscripcion inscripcion = new Inscripcion();

                inscripcion.setId(resultado.getInt("id"));
                inscripcion.setEquipoId(resultado.getInt("equipo_id"));
                inscripcion.setTorneoId(resultado.getInt("torneo_id"));

                int posicion = resultado.getInt("posicion");

                if (resultado.wasNull()) {
                    inscripcion.setPosicion(null);
                } else {
                    inscripcion.setPosicion(posicion);
                }

                lista.add(inscripcion);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }

    public List<Inscripcion> listarPorTorneo(int torneoId) {

        List<Inscripcion> lista = new ArrayList<>();

        String sql = "select * from inscripcion where torneo_id = ? order by posicion nulls last";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, torneoId);

            ResultSet resultado = sentencia.executeQuery();

            while (resultado.next()) {

                Inscripcion inscripcion = new Inscripcion();

                inscripcion.setId(resultado.getInt("id"));
                inscripcion.setEquipoId(resultado.getInt("equipo_id"));
                inscripcion.setTorneoId(resultado.getInt("torneo_id"));

                int posicion = resultado.getInt("posicion");

                if (resultado.wasNull()) {
                    inscripcion.setPosicion(null);
                } else {
                    inscripcion.setPosicion(posicion);
                }

                lista.add(inscripcion);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }

    public List<Inscripcion> listarPorNombreEquipo(String equipo) {

        List<Inscripcion> lista = new ArrayList<>();

        String sql = "select a.id, a.equipo_id, a.torneo_id, a.posicion from inscripcion as a inner join equipo as b on a.equipo_id = b.id where b.nombre like ? order by torneo_id";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, "%" + equipo + "%");

            ResultSet resultado = sentencia.executeQuery();

            while (resultado.next()) {

                Inscripcion inscripcion = new Inscripcion();

                inscripcion.setId(resultado.getInt("id"));
                inscripcion.setEquipoId(resultado.getInt("equipo_id"));
                inscripcion.setTorneoId(resultado.getInt("torneo_id"));

                int posicion = resultado.getInt("posicion");

                if (resultado.wasNull()) {
                    inscripcion.setPosicion(null);
                } else {
                    inscripcion.setPosicion(posicion);
                }

                lista.add(inscripcion);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }
}