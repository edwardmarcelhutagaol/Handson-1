package denganDI.notifier;

public class Main {
    public static void main(String[] args) {
        Notifier notifier = new EmailNotifier();

        UserService service = new UserService(notifier);

        service.process();
    }
}
