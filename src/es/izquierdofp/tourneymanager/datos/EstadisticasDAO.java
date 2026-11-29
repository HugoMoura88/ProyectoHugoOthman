package es.izquierdofp.tourneymanager.datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;
import java.util.LinkedHashMap;

public class EstadisticasDAO {

    public int equiposInscritos(int torneoId) {

        String sql = "select count(*) from inscripcion where torneo_id = ?";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, torneoId);

            ResultSet resultado = sentencia.executeQuery();

            if (resultado.next()) {
                return resultado.getInt(1);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return 0;
    }

    public double premioTotal() {

        String sql = "select sum(premio) from torneo";

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            if (resultado.next()) {
                return resultado.getDouble(1);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return 0;
    }

    public Map<String, Integer> ranking() {

        Map<String, Integer> ranking = new LinkedHashMap<>();

        String sql = """
                select equipo.nombre,
                sum(case
                    when inscripcion.posicion = 1 then 10
                    when inscripcion.posicion = 2 then 6
                    when inscripcion.posicion = 3 then 4
                    when inscripcion.posicion >= 4 then 1
                    else 0
                end) as puntos
                from equipo
                left join inscripcion on equipo.id = inscripcion.equipo_id
                group by equipo.id, equipo.nombre
                order by puntos desc, equipo.nombre
                """;

        try (Connection conexion = DatabaseManager.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                String nombre = resultado.getString("nombre");
                int puntos = resultado.getInt("puntos");

                ranking.put(nombre, puntos);
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        return ranking;
    }
}