/**
 * ISP: interfaz pequena y especifica. Los consumidores que solo envian
 * correos dependen unicamente de esta capacidad.
 * (Si en el futuro se soportan SMS o Push, se agregaran interfaces
 * propias, p. ej. SmsSender o PushSender, sin afectar a EmailSender.)
 */
public interface EmailSender {
    void sendEmail(String message);
}
