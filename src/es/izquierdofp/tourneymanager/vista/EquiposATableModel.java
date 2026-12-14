/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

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
        private String[] Columnas = {"ID","Nombre", "Ciudad", "Fundacion"};
        private List<Equipo> datos = new ArrayList<>();
        public void setDatos(List<Equipo> datos) {
        this.datos = datos;
        fireTableDataChanged();
        }
      public Equipo getEquipo(int fila) {
    return datos.get(fila);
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
        Equipo e = datos.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> e.getId();
            case 1 -> e.getNombre();
            case 2 -> e.getCiudad();
            case 3 -> e.getFundacion();
            default -> null;
        };
    }
        
        
        
    
}
