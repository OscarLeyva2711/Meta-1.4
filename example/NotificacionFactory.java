package org.example;

// NotificacionFactory.java
public interface NotificacionFactory {
    Notificador crearNotificador();
    Configurador crearConfigurador();
    Plantilla crearPlantilla();
}
