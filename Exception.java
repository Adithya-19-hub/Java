@FunctionalInterface
interface NotificationSender {
    void sendNotification(String recipent, String message);
}

// Concreate class - 1
class EmailSender implements NotificationSender {
    private String senderAddress;

    EmailSender(String senderAddress) {
        this.senderAddress = senderAddress;
    }

    @Override
    public void sendNotification(String recipent, String message) {
        System.out.println("Address: " + senderAddress + " " + recipent + " " + message);
    }
}

class SMSSender implements NotificationSender {
    private String gatewaynumber;

    SMSSender(String gatewaynumber) {
        this.gatewaynumber = gatewaynumber;
    }

    @Override
    public void sendNotification(String recipent, String message) {
        System.out.println(gatewaynumber + recipent + message);
    }
}


public class Exception {

    public static void main(String[] args) {
        // Task: Smart Notification sender.
        EmailSender mail = new EmailSender("Nandishpark apartments, B-105 flat, Bengalure Karnataka,");
        mail.sendNotification("Dear Adithya, ",
                "We are the HDFC bank to delightly say you that your recent withdrawal request is inprogress and it will be completed with in 72 hours");

        SMSSender a = new SMSSender("ASKLOJ9087");
        a.sendNotification("Deepak",
                "We are the HDFC bank to delightly say you that your recent withdrawal request is inprogress and it will be completed with in 72 hours");
    }
}