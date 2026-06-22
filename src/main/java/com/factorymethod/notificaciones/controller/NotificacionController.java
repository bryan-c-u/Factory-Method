package com.factorymethod.notificaciones.controller; 

import com.factorymethod.notificaciones.services.NotificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController  
@RequestMapping("/api/notificaciones") 
public class NotificacionController {
    
    @Autowired  // ← Inyección de dependencia
    private NotificacionService service;
    
    @GetMapping("/{tipo}")
    public String enviarNotificacion(@PathVariable String tipo) {
        return service.enviarNotificacion(tipo);
    }
    
    @GetMapping
    public String enviarNotificacionParam(@RequestParam String tipo) {
        return service.enviarNotificacion(tipo);
    }
}