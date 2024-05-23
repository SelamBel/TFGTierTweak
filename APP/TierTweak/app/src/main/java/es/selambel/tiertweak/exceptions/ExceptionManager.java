package es.selambel.tiertweak.exceptions;

public class ExceptionManager {
    public static String cutToMessage(Exception e) {
        String message = e.getMessage();
        if (message.contains(":")) {
            message = message.substring(message.indexOf(":") + 1);
        }
        return message.trim();

    }
}
