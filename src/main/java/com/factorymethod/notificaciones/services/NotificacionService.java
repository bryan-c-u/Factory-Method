package com.factorymethod.notificaciones.services; 

import com.factorymethod.notificaciones.interfaces.Notificacion;
import com.factorymethod.notificaciones.factory.NotificacionFactory;
import org.springframework.stereotype.Service;

@Service  
public class NotificacionService {
    
    public String enviarNotificacion(String tipo) {
        Notificacion notificacion = NotificacionFactory.crearNotificacion(tipo);
        return notificacion.enviar();
    }
}