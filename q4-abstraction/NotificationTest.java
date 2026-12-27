// NAME: AGYEKUM MICHEAL SHEM
// STUDENT ID: 22459785
// QUESTION:4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "Hello Ama, this is a reminder about your computer science lecture tomorrow."));
        service.add(new EmailNotification("student@example.com",
                "Your assignment has been received. Thank you for submitting it."));
        service.add(new PushNotification("tok_123456789",
                "You have a new notice from the faculty."));
        service.add(new SmsNotification("12345", "This message has an invalid phone number."));
        service.add(new SmsNotification("0207654321", "A".repeat(175)));

        System.out.println("Sending notifications:");
        double total = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", total);

        System.out.println("\nScheduling valid notifications:");
        service.scheduleAll("2026-12-27 09:00");

        // An abstract class cannot be instantiated directly:
        // Notification n = new Notification("recipient", "message");
        // Compiler error: Notification is abstract; cannot be instantiated.
    }
}
