package org.example;

// Main.java
public class Main {
    public static void main(String[] args) {
        // Ejemplo con Email: SendGrid principal, MailChimp respaldo
        NotificacionFactory factory = new SendGridFactory();
        NotificacionFactory respaldo = new MailChimpFactory();

        SistemaNotificaciones sistema = new SistemaNotificaciones(factory);
        sistema.inicializar();

        String[] configEmail = {"SG-123456", "miempresa.com"};
        sistema.configurarSistema(configEmail);

        System.out.println("\n=== Probando Plantilla ===");
        sistema.probarPlantilla("Su pedido ha sido enviado");

        System.out.println("\n=== Enviando Notificación ===");
        sistema.enviarNotificacion("cliente@email.com",
                "Su orden #1234 está lista", respaldo);
    }
}