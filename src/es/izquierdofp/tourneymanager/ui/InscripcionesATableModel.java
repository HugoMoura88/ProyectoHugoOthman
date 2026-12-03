/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.ui;

import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.modelo.Jugador;
import es.izquierdofp.tourneymanager.modelo.Inscripcion;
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

public class InscripcionesATableModel extends AbstractTableModel {
        private String[] Columnas = {"Equipo", "Torneo", "Posición"};
        private List<Inscripcion> datos = new ArrayList<>();
        private Map<Integer, String> nombresEquipos = new HashMap<>();
        private Map<Integer, String> nombresTorneos = new HashMap<>();
        public void setDatos(List<Torneo> datos, Map<Integer, String> nombresEquipos,Map<Integer, String> nombresTorneos) {
        this.datos = new ArrayList<>();
        this.nombresEquipos = nombresEquipos;
        this.nombresTorneos = nombresTorneos;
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
        Inscripcion i = datos.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> nombresEquipos.getOrDefault(i.getEquipoId(), " - ");
            case 1 -> nombresTorneos.getOrDefault(i.getTorneoId(), " - ");
            case 2 -> i.getPosicion();
            default -> null;
        };
    }
        
        
        
    
}
