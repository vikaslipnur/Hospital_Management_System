package TEST;

import java.util.List;
import java.util.Scanner;

import IMPL.PrescriptionDaoIMPL;
import POJO.Prescription;

public class PrescriptionTest {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        PrescriptionDaoIMPL dao = new PrescriptionDaoIMPL();

        int choice;
        do {
            System.out.println("\n=== Prescription Management ===");
            System.out.println("1. Add Prescription");
            System.out.println("2. Show All Prescriptions");
            System.out.println("3. Search Prescription By ID");
            System.out.println("4. Search Prescription By Patient Email");
            System.out.println("5. Update Prescription Quantity");
            System.out.println("6. Delete Prescription By ID");
            System.out.println("7. Delete Prescription By Email");
            System.out.println("8. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Medicine ID: ");
                    int medId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Medicine Name: ");
                    String medName = sc.nextLine();

                    System.out.print("Enter Medicine Price: ");
                    double price = sc.nextDouble();

                    Prescription p = new Prescription(0, medId, email, qty, medName, price);
                    boolean added = dao.addPrescription(p);
                    System.out.println(added ? "✅ Prescription Added Successfully!" : "❌ Failed to Add Prescription.");
                    break;

                case 2:
                    List<Prescription> plist = dao.getAllPrescriptions();
                    if (plist.isEmpty()) {
                        System.out.println("⚠️ No prescriptions found.");
                    } else {
                        plist.forEach(System.out::println);
                    }
                    break;

                case 3:
                    System.out.print("Enter Prescription ID: ");
                    int pid = sc.nextInt();
                    Prescription pres = dao.getPrescriptionById(pid);
                    System.out.println(pres != null ? pres : "⚠️ Prescription Not Found.");
                    break;

                case 4:
                    System.out.print("Enter Patient Email: ");
                    String searchEmail = sc.nextLine();
                    List<Prescription> byEmail = dao.getPrescriptionsByEmail(searchEmail);
                    if (byEmail.isEmpty()) {
                        System.out.println("⚠️ No prescriptions found for this email.");
                    } else {
                        byEmail.forEach(System.out::println);
                    }
                    break;

                case 5:
                    System.out.print("Enter Prescription ID to Update: ");
                    int upId = sc.nextInt();
                    System.out.print("Enter New Quantity: ");
                    int newQty = sc.nextInt();
                    boolean updated = dao.updatePrescriptionQuantity(upId, newQty);
                    System.out.println(updated ? "✅ Quantity Updated Successfully!" : "❌ Update Failed.");
                    break;

                case 6:
                    System.out.print("Enter Prescription ID to Delete: ");
                    int delId = sc.nextInt();
                    boolean deleted = dao.deletePrescriptionById(delId);
                    System.out.println(deleted ? "✅ Prescription Deleted!" : "❌ Deletion Failed.");
                    break;

                case 7:
                    System.out.print("Enter Patient Email to Delete Prescriptions: ");
                    String delEmail = sc.nextLine();
                    boolean deletedByEmail = dao.deletePrescriptionByEmail(delEmail);
                    System.out.println(deletedByEmail ? "✅ Prescriptions Deleted!" : "❌ Deletion Failed.");
                    break;

                case 8:
                    System.out.println("👋 Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("⚠️ Invalid Choice, Try Again.");
            }

        } while (choice != 8);

        sc.close();// TODO Auto-generated method stub
		
	}

}
