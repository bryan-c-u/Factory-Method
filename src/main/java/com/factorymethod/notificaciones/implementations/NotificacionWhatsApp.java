package com.factorymethod.notificaciones.implementations;  

import com.factorymethod.notificaciones.interfaces.Notificacion;;

public class NotificacionWhatsApp implements Notificacion {
    @Override
    public String enviar() {
        return "Notificación enviada por WHATSAPP";
    }
}