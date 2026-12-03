/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.ui;

import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.modelo.Jugador;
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

public class JugadoresATableModel extends AbstractTableModel {
        private String[] Columnas = {"Nick", "Nombre", "Rol", "Edad"};
        private List<Jugador> datos = new ArrayList<>();
        private Map<Integer, String> nombresRol = new HashMap<>();
        public void setDatos(List<Torneo> datos, Map<Integer, String> nombresJuegos) {
        this.datos = new ArrayList<>();
        this.nombresRol = nombresRol;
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
    public String getColumnNombre(int column) { 
        return Columnas[column]; 
    }
   
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Jugador j = datos.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> j.getNick();
            case 1 -> j.getNombre();
            case 2 -> nombresRol.getOrDefault(j.getRolId(), " - ");
            case 3 -> j.getEdad();
            default -> null;
        };
    }
        
        
        
    
}
