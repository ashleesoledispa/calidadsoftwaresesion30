/**
 * ISP: implementa solo la capacidad que realmente soporta (correo).
 * Ya no expone metodos sendSMS/sendPush que lanzaban UnsupportedOperationException.
 */
public class EmailNotification implements EmailSender {
    public void sendEmail(String message) { System.out.println("EMAIL: " + message); }
}
