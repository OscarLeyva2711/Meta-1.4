package org.example;
public class FirebasePlantilla implements Plantilla {
    private String estilo = "normal";

    @Override
    public String aplicarPlantilla(String mensaje) {
        return (estilo.equals("urgente")) ? "[PUSH URGENTE] " + mensaje : "[PUSH] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}