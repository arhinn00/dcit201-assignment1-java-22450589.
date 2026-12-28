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
        String r = getRecipient();
        if (r == null || r.length() != 10 || r.charAt(0) != '0') {
            return false;
        }
        for (int i = 0; i < r.length(); i++) {
            if (!Character.isDigit(r.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost() {
        int len = getMessage().length();
        int parts = (len + 159) / 160;
        if (parts < 1) {
            parts = 1;
        }
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime;
    }
}