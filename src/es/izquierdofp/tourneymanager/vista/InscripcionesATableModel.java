/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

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
        private String[] Columnas = {"ID","Equipo", "Torneo", "Posición"};
        private List<Inscripcion> datos = new ArrayList<>();
        private Map<Integer, String> nombresEquipos = new HashMap<>();
        private Map<Integer, String> nombresTorneos = new HashMap<>();
        public void setDatos(List<Inscripcion> datos, Map<Integer, String> nombresEquipos,Map<Integer, String> nombresTorneos) {
        this.datos = datos;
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
    public String getColumnName(int column) { 
        return Columnas[column]; 
    }
   
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Inscripcion i = datos.get(rowIndex);
        String tex = i.getPosicion()+"";
        if (i.getPosicion()==null){
            tex = "Sin posicion";
        }
        return switch (columnIndex) {
            case 0 -> i.getId();
            case 1 -> nombresEquipos.getOrDefault(i.getEquipoId(), " - ");
            case 2 -> nombresTorneos.getOrDefault(i.getTorneoId(), " - ");
            case 3 -> tex;
            default -> null;
        };
    }
        
        
        
    
}
