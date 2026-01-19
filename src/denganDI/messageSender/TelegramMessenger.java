package denganDI.messageSender;

public class TelegramMessenger implements Messenger {
    @Override
    public void sendMessage(String message) {
        System.out.println("Telegram:  " + message);
    }
}
