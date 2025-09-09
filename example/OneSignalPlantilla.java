package org.example;
public class OneSignalPlantilla implements Plantilla {
    private String estilo = "normal";

    @Override
    public String aplicarPlantilla(String mensaje) {
        return (estilo.equals("promocion")) ? "[PROMO PUSH] " + mensaje : "[ONESIGNAL PUSH] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}