package org.example;

// NexmoPlantilla.java
public class NexmoPlantilla implements Plantilla {
    private String estilo = "normal";

    @Override
    public String aplicarPlantilla(String mensaje) {
        return (estilo.equals("info")) ? "[INFO Nexmo] " + mensaje : "[NEXMO SMS] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}