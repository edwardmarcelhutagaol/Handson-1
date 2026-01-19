package denganDI.messageSender;

public class Main {
    public static void main(Messenger messenger) {
        Messenger messanger = new WhatsAppMessanger();
        MessageSender sender = new MessageSender(messenger);
        sender.send("Halo Dependency Injection");
    }
}
