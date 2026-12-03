package berlanga_diaz.relojdigitalcomponente.componente.reloj;

import java.util.EventObject;
/**
 * @author Jaime Berlanga Diaz
 * Evento que se dispara cuando el reloj digital alcanza la hora configurada para la alarma.
 */
public class AlarmaEvent extends EventObject{
    
    private final String mensaje;
    private final int hora;
    private final int minuto;
    
    public AlarmaEvent(Object source, String mensaje, int hora, int minuto){
        super(source);
        this.mensaje = mensaje;
        this.hora = hora;
        this.minuto = minuto;
    }
    
    public String getMensaje(){
        return mensaje;
    }
    
    public int getHora(){
        return hora;
    }
    
    public int getMinuto(){
        return minuto;
    }   
}
