public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new EmailNotification("ama@st.ug.edu.gh",
                "Your course registration is now open on the student portal."));
        service.add(new PushNotification("tok_a1b2c3d4e5", "New quiz posted on Sakai."));
        service.add(new SmsNotification("12345", "This one will fail."));
        service.add(new SmsNotification("0209876543",
                "Dear student, the mid-semester examination has been moved to Friday. "
                + "Please report to the examination hall thirty minutes early with your "
                + "student ID card. Latecomers will not be admitted."));

        double total = service.sendAll();
        System.out.printf("%nTotal cost: GHS %.2f%n%n", total);
        service.scheduleAll("2027-01-11 09:00");
    }
}
