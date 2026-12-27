// Name: NANCY OYEDI TEYE | Student ID: 22480154 | Question 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) { super(recipient, message); }

    @Override
    public String getChannel() { return "SMS"; }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int characters = getMessage().length();
        return Math.max(1, (characters + 159) / 160) * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
