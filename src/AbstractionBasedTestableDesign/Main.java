package AbstractionBasedTestableDesign;

public class Main {
    public static void main(String[] args) {
        AlertService sms = new SMSService1();             // You can swap easily
        AlertService email = new EmailService();

        NotificationService notifier1 = new NotificationService(sms);
        notifier1.sendAlert("Disk space low!");

        NotificationService notifier2 = new NotificationService(email);
        notifier2.sendAlert("New user registered!");
    }
}

