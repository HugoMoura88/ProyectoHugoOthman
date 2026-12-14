/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author 2DAM
 */
public class TorneoATableModel extends AbstractTableModel {
        private String[] Columnas = {"ID","Nombre", "Juego", "Fecha", "Premio", "Online"};
        private List<Torneo> datos = new ArrayList<>();
        private Map<Integer, String> nombresJuegos = new HashMap<>();
        public void setDatos(List<Torneo> datos, Map<Integer, String> nombresJuegos) {
        this.datos = datos;
        this.nombresJuegos = nombresJuegos;
        fireTableDataChanged();
        }
    @Override
    public int getRowCount() {
        return datos.size();
    }

    @Override
    public int getColumnCount() {
       return Columnas.length;
    }
    public String getColumnName(int column) { 
        return Columnas[column]; 
    }
   
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Torneo t = datos.get(rowIndex);
        String tex = "";
        if (t.isOnline()){
            tex="Online";
        } else {
            tex="Offline";
        }
        return switch (columnIndex) {
            case 0 -> t.getId();
            case 1 -> t.getNombre();
            case 2 -> nombresJuegos.getOrDefault(t.getJuegoId(), " - ");
            case 3 -> t.getFecha();
            case 4 -> t.getPremio();
            case 5 -> tex;
            default -> null;
        };
    }
        
        
        
    
}
