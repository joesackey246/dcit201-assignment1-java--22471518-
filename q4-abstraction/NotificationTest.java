// Name: Joseph Sackey | Student ID: 22471518 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lab is at 2pm."));
        service.add(new SmsNotification("0209876543", "A".repeat(200)));
        service.add(new SmsNotification("12345", "This should fail."));
        service.add(new EmailNotification("ama@example.com", "Your assignment marks have been released."));
        service.add(new PushNotification("tok_abc12345", "Class cancelled today."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}