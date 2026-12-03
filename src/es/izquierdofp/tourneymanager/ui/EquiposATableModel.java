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

public class EquiposATableModel extends AbstractTableModel {
        private String[] Columnas = {"Nombre", "Ciudad", "Fundacion"};
        private List<Equipo> datos = new ArrayList<>();
        public void setDatos(List<Torneo> datos, Map<Integer, String> nombresJuegos) {
        this.datos = new ArrayList<>();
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
        Equipo e = datos.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> e.getNombre();
            case 1 -> e.getCiudad();
            case 2 -> e.getFundacion();
            default -> null;
        };
    }
        
        
        
    
}
