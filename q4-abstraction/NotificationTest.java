// Name: Richmond Odumanye  |
// Student ID: 22474236
// Question: Q4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "A".repeat(175); // > 160 chars -> 2 segments = GHS 0.10

        service.add(new SmsNotification("0241234567", "Mid-semester exam timetable is out."));
        service.add(new SmsNotification("0559876543", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Lab submission reminder for DCIT 201."));
        service.add(new PushNotification("tok_device98765", "New announcement in Sakai."));
        service.add(new EmailNotification("invalid-email", "This should fail validation."));

        System.out.println("--- Sending All ---");
        double totalCost = service.sendAll();
        System.out.printf("Total cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println("--- Scheduling All ---");
        service.scheduleAll("2026-12-30 08:30");
    }
}