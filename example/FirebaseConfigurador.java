package org.example;
public class FirebaseConfigurador implements Configurador {
    private String apiKey;
    private String proyecto;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.proyecto = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "Firebase - API Key: " + apiKey + ", Proyecto: " + proyecto;
    }
}