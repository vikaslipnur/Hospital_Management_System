package TEST;

import java.util.List;
import java.util.Scanner;

import IMPL.MedicineDaoIMPL;
import POJO.Medicine;

public class MedicineTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        
		MedicineDaoIMPL mdao = new MedicineDaoIMPL();
        Medicine med = null;
        boolean flag;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your choice:");
        System.out.println("1. Add Medicine");
        System.out.println("2. Update Medicine");
        System.out.println("3. Delete Medicine");
        System.out.println("4. List All Medicines");
        System.out.println("5. Search Medicine by ID");
        System.out.println("6. Search Medicine by Name");
        System.out.println("7. Search Medicine by Category");

        int choice = sc.nextInt();
        sc.nextLine();  // consume leftover newline

        switch (choice) {
            
            case 1: {
                System.out.println("Enter Medicine Name:");
                String medicineName = sc.nextLine();

                System.out.println("Enter Medicine Type:");
                String type = sc.nextLine();

                System.out.println("Enter Medicine Category:");
                String category = sc.nextLine();

                System.out.println("Enter Medicine Description:");
                String description = sc.nextLine();

                System.out.println("Enter Medicine Price:");
                double price = sc.nextDouble();
                sc.nextLine();

                System.out.println("Enter Medicine Manufacturer:");
                String manufacturer = sc.nextLine();

                // create object
                med = new Medicine(0, medicineName, type, category, description, price, manufacturer);

                flag = mdao.addMedicine(med);

                if (flag) 
                    System.out.println("✅ Medicine added successfully!");
                else 
                    System.out.println("❌ Medicine not added.");
                break;
            }
            
            case 2: {
                System.out.println("Enter existing Medicine ID to update:");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Medicine Name:");
                String name = sc.nextLine();

                System.out.println("Enter Medicine Type:");
                String type = sc.nextLine();

                System.out.println("Enter Medicine Category:");
                String category = sc.nextLine();

                System.out.println("Enter Medicine Description:");
                String description = sc.nextLine();

                System.out.println("Enter Medicine Price:");
                double price = sc.nextDouble();
                sc.nextLine();

                System.out.println("Enter Medicine Manufacturer:");
                String manufacturer = sc.nextLine();

                med = new Medicine(id, name, type, category, description, price, manufacturer);

                flag = mdao.updateMedicine(med);
                if (flag) 
                    System.out.println("✅ Medicine updated successfully!");
                else 
                    System.out.println("❌ Medicine not updated.");
                break;
            }
            
            case 3: {
                System.out.println("Enter Medicine ID to delete:");
                int id = sc.nextInt();
                
                flag = mdao.deleteMedicine(id);
                if (flag) 
                    System.out.println("✅ Medicine deleted successfully!");
                else 
                    System.out.println("❌ Medicine not deleted.");
                break;
            }
            
            case 4: {
                List<Medicine> list = mdao.getAllMedicines();
                if (list != null && !list.isEmpty()) {
                    for (Medicine med1 : list) {
                        System.out.println(med1);
                        System.out.println("_________________________________________________");
                    }
                } else {
                    System.out.println("No medicines found.");
                }
                break;
            }
            
            case 5: {
                System.out.println("Enter Medicine ID:");
                int id = sc.nextInt();
                
                Medicine med1 = mdao.searchMedicine(id);
                if (med1 != null) 
                    System.out.println(med1);
                else 
                    System.out.println("❌ Medicine not found.");
                break;
            }
            
            case 6: {
                System.out.println("Enter Medicine Name to search:");
                String name = sc.next();
                
                List<Medicine> list = mdao.searchMedicineByName(name);
                if (list != null && !list.isEmpty()) {
                    for (Medicine med1 : list) {
                        System.out.println(med1);
                        System.out.println("_________________________________________________");
                    }
                } else {
                    System.out.println("❌ No medicines found with this name.");
                }
                break;
            }
            
            case 7: {
                System.out.println("Enter Medicine Category to search:");
                String category = sc.next();
                
                List<Medicine> list = mdao.searchMedicineByCategory(category);
                if (list != null && !list.isEmpty()) {
                    for (Medicine med1 : list) {
                        System.out.println(med1);
                        System.out.println("_________________________________________________");
                    }
                } else {
                    System.out.println("❌ No medicines found in this category.");
                }
                break;
            }
            
            default:
                System.out.println("⚠️ Invalid input!");
        }

        sc.close();
    }
}
		




