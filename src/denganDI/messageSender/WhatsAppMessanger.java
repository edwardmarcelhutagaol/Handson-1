package denganDI.messageSender;

public class WhatsAppMessanger implements Messenger {
   @Override
   public void sendMessage(String message){
       System.out.println("WhatsApp:  " + message);
   }
}
