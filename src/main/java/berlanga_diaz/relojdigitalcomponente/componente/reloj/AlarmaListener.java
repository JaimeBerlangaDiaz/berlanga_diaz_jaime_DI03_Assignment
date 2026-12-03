
package berlanga_diaz.relojdigitalcomponente.componente.reloj;

import java.util.EventListener;
/*
* @author Jaime Berlanga Diaz
*Interfaz que deben implementar las clases que quieran escuchar cuando suena la alarma del reloj
*/
public interface AlarmaListener extends EventListener {

    // Se ejecuta automáticamente cuando el reloj alcanza la hora y el minuto configurados
    void onAlarmaActivada(AlarmaEvent evento);
}
