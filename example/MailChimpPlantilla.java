package org.example;

// MailChimpPlantilla.java
public class MailChimpPlantilla implements Plantilla {
    private String estilo = "normal";

    @Override
    public String aplicarPlantilla(String mensaje) {
        if (estilo.equals("promocion")) {
            return "[PROMOCIÓN] " + mensaje;
        }
        return "[NEWSLETTER] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}
