// Name: NANCY OYEDI TEYE | Student ID: 22480154 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        String longMessage = "This is a longer SMS message that contains more than one hundred and sixty characters. "
                + "It is used to demonstrate that the SMS cost is calculated for every 160 characters or part thereof.";

        service.add(new SmsNotification("0241234567", "Your registration is confirmed."));
        service.add(new EmailNotification("student@example.com", "Your course materials are ready."));
        service.add(new PushNotification("tok_1234567890", "You have a new notice."));
        service.add(new SmsNotification("12345", "This recipient is invalid."));
        service.add(new SmsNotification("0551234567", longMessage));

        System.out.println("Sending notifications:");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        System.out.println("\nScheduling notifications:");
        service.scheduleAll("2027-01-05 09:00");
    }
}
