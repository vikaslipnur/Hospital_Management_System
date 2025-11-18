package POJO;

public class Medicine {

	private int medicineId;
    private String medicineName;
    private String type;        // Tablet, Syrup, Injection
    private String category;    // Antibiotic, Painkiller etc.
    private String description;
    private double price;
    private String manufacturer;

    public Medicine() {}

    public Medicine(int medicineId, String medicineName, String type, String category, String description, double price, String manufacturer) {
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.type = type;
        this.category = category;
        this.description = description;
        this.price = price;
        this.manufacturer = manufacturer;
    }

    public int getMedicineId() {
        return medicineId;
    }
    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }

    public String getMedicineName() {
        return medicineName;
    }
    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public String getManufacturer() {
        return manufacturer;
    }
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    @Override
    public String toString() {
        return "Medicine [Id=" + medicineId + ", Name=" + medicineName + ", Type=" + type +
                ", Category=" + category + ", Description=" + description +
                ", Price=" + price + ", Manufacturer=" + manufacturer + "]";
    }

}
