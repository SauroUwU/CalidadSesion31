package ocp;

interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("[EMAIL] Enviando: " + message);
    }
}

class SMSNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("[SMS] Enviando: " + message);
    }
}

class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("[PUSH] Enviando: " + message);
    }
}

class NotificationService {
    public void notifyUser(Notification notification, String message) {
        notification.send(message);
    }
}

public class Main {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        
        System.out.println("--- Ejecución con Principio OCP Aplicado ---");
        service.notifyUser(new EmailNotification(), "Bienvenido al sistema.");
        service.notifyUser(new SMSNotification(), "Su código de verificación es 1234.");
        service.notifyUser(new PushNotification(), "Tiene un nuevo mensaje en la plataforma.");
    }
}