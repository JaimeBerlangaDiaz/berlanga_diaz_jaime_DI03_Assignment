package berlanga_diaz.relojdigitalcomponente.componente.reloj;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.Timer;

/**
 *
 * @author Jaime Berlanga Diaz
 * 
 * Componente Visual de reloj digital reutilizable con soporte para formato 12H/24H
 * y alarma con eventos.
 */

public class RelojDigital extends JLabel {
    
    // Propiedades públicas del componente (visibles en el panel de propiedades de NetBeans)
    public boolean formato24Horas = true;
    public boolean alarmaActiva = false;
    public int horaAlarma = 8;
    public int minutoAlarma = 0;
    public String mensajeAlarma = "¡Alarma!";

    // Lista de oyentes registrados para recibir el evento cuando suene la alarma
    private final List<AlarmaListener> listeners = new ArrayList<>();

    // Temporizador que refresca la hora cada 1000 ms (1 segundo)
    private final Timer temporizador;

    // Guarda el minuto en que saltó la alarma por última vez para no repetir el aviso cada segundo
    private int ultimoMinutoDisparado = -1;

    private static final DateTimeFormatter FORMATO_24H = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter FORMATO_12H = DateTimeFormatter.ofPattern("hh:mm:ss a");

    public RelojDigital() {
        // Aspecto visual base del reloj digital
        setFont(new Font("Consolas", Font.BOLD, 24));
        setHorizontalAlignment(CENTER);

        // Actualizamos la hora de inmediato y arrancamos el temporizador de 1 segundo
        actualizarHora();
        temporizador = new Timer(1000, (ActionEvent e) -> {
            actualizarHora();
            comprobarAlarma();
        });
        temporizador.start();
    }

    // Formatea y muestra la hora actual según el formato elegido (24h o 12h)
    private void actualizarHora() {
        LocalTime ahora = LocalTime.now();
        DateTimeFormatter formateador = formato24Horas ? FORMATO_24H : FORMATO_12H;
        setText(ahora.format(formateador));
    }

    // Comprueba si la alarma está activa y coincide con la hora y el minuto actuales
    private void comprobarAlarma() {
        LocalTime ahora = LocalTime.now();
        int horaActual = ahora.getHour();
        int minutoActual = ahora.getMinute();

        // Reiniciamos el control del minuto si hemos cambiado a otro minuto distinto
        if (minutoActual != ultimoMinutoDisparado) {
            ultimoMinutoDisparado = -1;
        }

        if (alarmaActiva
                && horaActual == horaAlarma
                && minutoActual == minutoAlarma
                && ultimoMinutoDisparado != minutoActual) {

            ultimoMinutoDisparado = minutoActual;
            dispararEventoAlarma(horaActual, minutoActual);
        }
    }

    // Notifica a todos los oyentes suscritos creando un AlarmaEvent
    private void dispararEventoAlarma(int hora, int minuto) {
        AlarmaEvent evento = new AlarmaEvent(this, mensajeAlarma, hora, minuto);
        for (AlarmaListener listener : listeners) {
            listener.onAlarmaActivada(evento);
        }
    }

    // Métodos para registrar y eliminar oyentes de alarma
    public void addAlarmaListener(AlarmaListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeAlarmaListener(AlarmaListener listener) {
        listeners.remove(listener);
    }

    // Getters y setters de las propiedades del componente
    public boolean isFormato24Horas() {
        return formato24Horas;
    }

    public void setFormato24Horas(boolean formato24Horas) {
        this.formato24Horas = formato24Horas;
        actualizarHora();
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        this.alarmaActiva = alarmaActiva;
        // Si se vuelve a activar la alarma, permitimos que vuelva a comprobar en el minuto actual
        if (alarmaActiva) {
            ultimoMinutoDisparado = -1;
        }
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        if (horaAlarma >= 0 && horaAlarma <= 23) {
            this.horaAlarma = horaAlarma;
            ultimoMinutoDisparado = -1;
        }
    }

    public int getMinutoAlarma() {
        return minutoAlarma;
    }

    public void setMinutoAlarma(int minutoAlarma) {
        if (minutoAlarma >= 0 && minutoAlarma <= 59) {
            this.minutoAlarma = minutoAlarma;
            ultimoMinutoDisparado = -1;
        }
    }

    public String getMensajeAlarma() {
        return mensajeAlarma;
    }

    public void setMensajeAlarma(String mensajeAlarma) {
        this.mensajeAlarma = mensajeAlarma;
    }
}
