package org.example;

// SendGridPlantilla.java
public class SendGridPlantilla implements Plantilla {
    private String estilo = "normal";

    @Override
    public String aplicarPlantilla(String mensaje) {
        if (estilo.equals("urgente")) {
            return "[URGENTE] " + mensaje;
        }
        return "[EMAIL] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}
