package TEST;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import IMPL.AppointmentDaoIMPL;
import IMPL.LoginDaoIMPL;
import POJO.Appointment;

public class AdminAppointmentTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        LoginDaoIMPL loginDao = new LoginDaoIMPL();
        AppointmentDaoIMPL aimpl = new AppointmentDaoIMPL();

        System.out.println("=== Admin Login ===");
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        boolean login = loginDao.adminLogin(username, password);

        if (login) {
            System.out.println("✅ Login Successful!");

            boolean exit = false;
            while (!exit) {
                System.out.println("\n1 --> Show All Appointments");
                System.out.println("2 --> Show Appointment By ID");
                System.out.println("3 --> Change Appointment Status");
                System.out.println("4 --> Logout");
                System.out.print("Enter choice: ");
                int option = sc.nextInt();
                sc.nextLine();

                switch (option) {
                    case 1:
                        List<Appointment> list = aimpl.getAllAppointments();
                        if (list.isEmpty()) System.out.println("No appointments found.");
                        else list.forEach(System.out::println);
                        break;

                    case 2:
                        System.out.print("Enter Appointment ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        Appointment appt = aimpl.getAppointmentById(id);
                        System.out.println(appt != null ? appt : "No appointment found.");
                        break;

                    case 3:
                        System.out.print("Enter Appointment ID: ");
                        int aid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter New Status: ");
                        String status = sc.nextLine();
                        boolean updated = aimpl.updateAppointmentStatus(status, aid);
                        System.out.println(updated ? "✅ Status updated." : "❌ Failed to update.");
                        break;

                    case 4:
                        exit = true;
                        System.out.println("Logging out... Goodbye!");
                        break;

                    default:
                        System.out.println("⚠️ Invalid choice.");
                }
            }

        } else {
            System.out.println("❌ Invalid admin credentials!");
        }

        sc.close();

	        }
	}

