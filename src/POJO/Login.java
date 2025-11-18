package POJO;

public class Login {

	private String adminUsername;
    private String adminPassword;

    // Default constructor
    public Login() {}

    // Parameterized constructor
    public Login(String adminUsername, String adminPassword) {
        this.adminUsername = adminUsername;
        this.adminPassword = adminPassword;
    }

    // Getter and Setter methods
    public String getAdminUsername() {
        return adminUsername;
    }

    public void setAdminUsername(String adminUsername) {
        this.adminUsername = adminUsername;
    }

    public String getAdminPassword() {
        return adminPassword;
    }

    public void setAdminPassword(String adminPassword) {
        this.adminPassword = adminPassword;
    }

    @Override
    public String toString() {
        return "AdminLogin [Username=" + adminUsername + ", Password=" + adminPassword + "]";
    }
}
