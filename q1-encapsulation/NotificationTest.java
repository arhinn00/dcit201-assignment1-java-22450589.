public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        String longSms = "This is a long SMS reminder for DCIT 201 students so we can check how the 160 character cost rule works when a message goes over one SMS part.";

        service.add(new SmsNotification("0245678901", longSms));
        service.add(new EmailNotification("farhin@ug.edu.gh", "Assignment reminder"));
        service.add(new PushNotification("tok_fiifi98765", "New Sakai notice"));
        service.add(new EmailNotification("bad-email", "Should fail"));

        double total = service.sendAll();
        System.out.println("Total cost: " + total);
        service.scheduleAll("Tomorrow 9am");
    }
}