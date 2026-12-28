import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> list = new ArrayList<>();

    public void add(Notification n) {
        list.add(n);
    }

    public double sendAll() {
        double total = 0;
        for (int i = 0; i < list.size(); i++) {
            Notification n = list.get(i);
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total = total + n.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (int i = 0; i < list.size(); i++) {
            Notification n = list.get(i);
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}