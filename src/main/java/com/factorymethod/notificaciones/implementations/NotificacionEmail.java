package com.factorymethod.notificaciones.implementations;  

import com.factorymethod.notificaciones.interfaces.Notificacion;;

public class NotificacionEmail implements Notificacion {
    @Override
    public String enviar() {
        return " Notificación enviada por CORREO ELECTRÓNICO";
    }
}