package denganDI.notifier;

public class UserService {
    private Notifier notifier;

    public UserService(Notifier norifier){
        this.notifier = notifier;
    }

    public void process(){
        notifier.notifyUser("User berhasil didaftarkan");
    }
}
