// Name: Nelson Amoako Yeboah | Student ID: 22442004 | Question: Q4

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int segments = (int) Math.ceil(getMessage().length() / 160.0);
        return Math.max(1, segments) * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[SMS] Scheduled to %s for %s", getRecipient(), dateTime);
    }
}