package carrentalpackage.Carrental.DTO;





public class AdminDto {
    private int serialno;

    private String adminid;


    private String role;

    private String password;

    public AdminDto(int serialno, String adminid, String role, String password) {
        this.serialno = serialno;
        this.adminid = adminid;
        this.role = role;
        this.password = password;
    }

    public AdminDto(String adminid, String role, String password) {
        this.adminid = adminid;
        this.role = role;
        this.password = password;
    }

    public AdminDto() {
    }

    public int getSerialno() {
        return serialno;
    }

    public void setSerialno(int serialno) {
        this.serialno = serialno;
    }

    public String getAdminid() {
        return adminid;
    }

    public void setAdminid(String adminid) {
        this.adminid = adminid;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}