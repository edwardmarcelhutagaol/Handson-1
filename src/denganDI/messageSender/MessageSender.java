package denganDI.messageSender;

public class MessageSender {
    private Messenger messenger;

    public MessageSender(Messenger messenger){
        this.messenger = messenger;
    }
    public void send(String message) {
        messenger.sendMessage(message);
    }
}
