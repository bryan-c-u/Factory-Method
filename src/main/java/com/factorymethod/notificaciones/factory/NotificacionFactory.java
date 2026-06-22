package com.factorymethod.notificaciones.factory;  

import com.factorymethod.notificaciones.interfaces.Notificacion;
import com.factorymethod.notificaciones.implementations.NotificacionEmail;
import com.factorymethod.notificaciones.implementations.NotificacionSMS;
import com.factorymethod.notificaciones.implementations.NotificacionWhatsApp;

public class NotificacionFactory {
    
    public static Notificacion crearNotificacion(String tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de notificación no puede ser nulo");
        }
        
        switch (tipo.toLowerCase()) {
            case "email":
                return new NotificacionEmail();
            case "sms":
                return new NotificacionSMS();
            case "whatsapp":
                return new NotificacionWhatsApp();
            default:
                throw new IllegalArgumentException(
                    "Tipo de notificación no válido: " + tipo
                );
        }
    }
}