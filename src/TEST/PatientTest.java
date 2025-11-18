package TEST;
	
import java.util.List;
import java.util.Scanner;

import IMPL.PatientDauIMPL;
import POJO.Patient;

public class PatientTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int choice;
        int patientID;

        String patientName;
        int patientAge;
        String gender;
        String contactNumber;
        String address;
        String disease;
        String admissionDate;
        String email;
        String password;

        Patient p = new Patient();
        PatientDauIMPL pdimpl = new PatientDauIMPL();
        boolean flag;

        do {
            System.out.println("\n=== PATIENT MANAGEMENT MENU ===");
            System.out.println("1. Add Patient");
            System.out.println("2. Update Patient");
            System.out.println("3. Delete Patient");
            System.out.println("4. Get Patient By ID");
            System.out.println("5. Get All Patients");
            System.out.println("6. Get Patient By Name");
            System.out.println("7. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: {
                    System.out.print("Enter Patient Name: ");
                    patientName = sc.nextLine();

                    System.out.print("Enter Patient Age: ");
                    patientAge = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Gender: ");
                    gender = sc.nextLine();

                    System.out.print("Enter Patient Contact Number: ");
                    contactNumber = sc.nextLine();

                    System.out.print("Enter Patient Address: ");
                    address = sc.nextLine();

                    System.out.print("Enter Patient Disease: ");
                    disease = sc.nextLine();

                    System.out.print("Enter Patient Admission Date (yyyy-MM-dd): ");
                    admissionDate = sc.nextLine();

                    System.out.print("Enter Patient Email: ");
                    email = sc.nextLine();

                    System.out.print("Enter Patient Password: ");
                    password = sc.nextLine();

                    p = new Patient(patientName, patientAge, gender, contactNumber, address, disease, admissionDate, email, password);

                    flag = pdimpl.addPatient(p);

                    if (flag) {
                        System.out.println("✅ Patient Successfully Inserted.");
                    } else {
                        System.out.println("❌ Patient Insertion Failed.");
                    }
                    break;
                }

                case 2: {
                    System.out.print("Enter Patient ID to Update: ");
                    patientID = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    patientName = sc.nextLine();

                    System.out.print("Enter Patient Age: ");
                    patientAge = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Gender: ");
                    gender = sc.nextLine();

                    System.out.print("Enter Patient Contact Number: ");
                    contactNumber = sc.nextLine();

                    System.out.print("Enter Patient Address: ");
                    address = sc.nextLine();

                    System.out.print("Enter Patient Disease: ");
                    disease = sc.nextLine();

                    System.out.print("Enter Patient Admission Date (yyyy-MM-dd): ");
                    admissionDate = sc.nextLine();

                    System.out.print("Enter Patient Email: ");
                    email = sc.nextLine();

                    System.out.print("Enter Patient Password: ");
                    password = sc.nextLine();

                    // Set data into Patient object
                    p.setPatientID(patientID);
                    p.setPatientName(patientName);
                    p.setPatientAge(patientAge);
                    p.setGender(gender);
                    p.setContactNumber(contactNumber);
                    p.setAddress(address);
                    p.setDisease(disease);
                    p.setAdmissionDate(admissionDate);
                    p.setEmail(email);
                    p.setPassword(password);

                    flag = pdimpl.updatePatient(p);

                    if (flag) {
                        System.out.println("✅ Patient Updated Successfully!");
                    } else {
                        System.out.println("❌ Patient Update Failed!");
                    }
                    break;
                }

                case 3: {
                    System.out.print("Enter Patient ID to Delete: ");
                    patientID = sc.nextInt();
                    flag = pdimpl.deletePatient(patientID);
                    if (flag) {
                        System.out.println("✅ Patient Deleted Successfully!");
                    } else {
                        System.out.println("❌ Patient Deletion Failed!");
                    }
                    break;
                }

                case 4: {
                    System.out.print("Enter Patient ID to Search: ");
                    patientID = sc.nextInt();
                    Patient p1 = pdimpl.getPatientById(patientID);
                    if (p1 != null) {
                        System.out.println(p1);
                    } else {
                        System.out.println("❌ Patient Not Found.");
                    }
                    break;
                }

                case 5: {
                    List<Patient> allPatients = pdimpl.getAllPatients();
                    if (allPatients != null && !allPatients.isEmpty()) {
                        for (Patient pat : allPatients) {
                            System.out.println(pat);
                        }
                    } else {
                        System.out.println("No Patients Found.");
                    }
                    break;
                }

                case 6: {
                    System.out.print("Enter Patient Name to Search: ");
                    String nameSearch = sc.nextLine();
                    List<Patient> searchList = pdimpl.getPatientByName(nameSearch);
                    if (searchList != null && !searchList.isEmpty()) {
                        for (Patient pat : searchList) {
                            System.out.println(pat);
                        }
                    } else {
                        System.out.println("❌ No Matching Patients Found.");
                    }
                    break;
                }

                case 7: {
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                }

                default:
                    System.out.println("❌ Invalid Choice. Try Again.");
            }

        } while (true);
	}
	
}
