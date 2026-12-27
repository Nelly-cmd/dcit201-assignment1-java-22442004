// Name: Nelson Amoako Yeboah | Student ID: 22442004 | Question: Q4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Reminder: DCIT 201 Assignment 1 is due this Friday at 11:59 PM. "
                + "Please ensure your GitHub repository is public, contains all four question folders "
                + "and a complete README.md, and upload the downloaded ZIP file to Sakai on time.";

        service.add(new SmsNotification("0241234567", "Class moved to Room 204."));
        service.add(new SmsNotification("0209876543", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Your lab report has been graded."));
        service.add(new PushNotification("tok_abc123456789", "New announcement posted on Sakai."));
        service.add(new EmailNotification("invalid-email", "This should fail validation."));

        System.out.println("--- Sending All ---");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost: GHS %.2f%n", totalCost);

        System.out.println("\n--- Scheduling All ---");
        service.scheduleAll("2026-11-15 09:00");
    }
    Notification n = new Notification("0241234567", "Test");
}