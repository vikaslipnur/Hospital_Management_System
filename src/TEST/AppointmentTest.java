package TEST;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import IMPL.AppointmentDaoIMPL;
import IMPL.LoginDaoIMPL;
import POJO.Appointment;

public class AppointmentTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
        AppointmentDaoIMPL appointmentDao = new AppointmentDaoIMPL();
        LoginDaoIMPL loginDao = new LoginDaoIMPL();

        System.out.println("=== Patient Login ===");
        System.out.print("Enter Patient ID: ");
        int patientId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (loginDao.patientLogin(patientId, password)) {
            System.out.println("✅ Login Successful!");

            boolean exit = false;
            while (!exit) {
                System.out.println("\n1 --> Book Appointment");
                System.out.println("2 --> Show My Appointments");
                System.out.println("3 --> Logout");
                System.out.print("Enter choice: ");
                int option = sc.nextInt();
                sc.nextLine();

                switch (option) {
                    case 1:
                        System.out.print("Enter Doctor Name: ");
                        String doctor = sc.nextLine();

                        System.out.print("Enter Appointment Date & Time (yyyy-MM-dd HH:mm): ");
                        String dateStr = sc.nextLine();
                        LocalDateTime dt = LocalDateTime.parse(dateStr,
                                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

                        Appointment a = new Appointment();
                        a.setPatientId(patientId);
                        a.setDoctorName(doctor);
                        a.setAppointmentDate(dt);
                        a.setStatus("Scheduled");

                        if (appointmentDao.bookAppointment(a))
                            System.out.println("✅ Appointment Booked Successfully!");
                        else
                            System.out.println("❌ Failed to Book Appointment.");
                        break;

                    case 2:
                        List<Appointment> myAppointments = appointmentDao.getAppointmentsByPatientId(patientId);
                        if (myAppointments.isEmpty())
                            System.out.println("⚠️ You have no appointments.");
                        else {
                            for (Appointment appt : myAppointments) {
                                System.out.println(appt);
                            }
                        }
                        break;

                    case 3:
                        exit = true;
                        System.out.println("Logging out... Goodbye!");
                        break;

                    default:
                        System.out.println("⚠️ Invalid choice.");
                }
            }

        } else {
            System.out.println("❌ Invalid credentials!");
        }

        sc.close();

	}

}
