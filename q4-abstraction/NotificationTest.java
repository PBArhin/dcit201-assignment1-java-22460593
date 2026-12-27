// Name: PAOLO BUABENG ARHIN
// Student ID: 22460593
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lab moved to Friday."));
        service.add(new SmsNotification("0209876543",
                "Dear student, registration for the second semester opens on Monday. "
                + "Please pay your fees and register all your courses before the deadline, "
                + "or you may not be allowed to write the examinations."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are ready."));
        service.add(new EmailNotification("kofi.example.com", "This address has no @ sign."));
        service.add(new PushNotification("tok_abc123456", "New notice on the portal."));
        service.add(new PushNotification("tok_1", "This token is too short."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        service.scheduleAll("2027-01-05 09:00");
    }
}
