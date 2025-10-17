/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Funciones;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author cdavi
 */
public class HistorialBancario implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String accion;
    private double monto;
    private LocalDateTime fecha;
    
    public HistorialBancario(String _accion, double _monto){
        this.accion = _accion;
        this.monto = _monto;
        this.fecha = LocalDateTime.now();
    }

    public String getAccion(){
        return accion;
    }

    public double getMonto(){
        return monto;
    }


    @Override
    public String toString() {
        
        DateTimeFormatter formateador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("%s | %s | $%.2f |", fecha.format(formateador), accion, monto);
    }
}
