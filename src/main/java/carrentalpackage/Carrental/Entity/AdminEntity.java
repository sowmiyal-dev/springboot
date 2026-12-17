package carrentalpackage.Carrental.Entity;

import jakarta.persistence.*;


@Entity // table created
@Table(name = "Admin_table")
public class AdminEntity {
    @Id //=>primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)// =>mysql datbase  sequence=psql,table=>mango
    private int serialno;
    @Column(unique = true,name = "admin_id_info")
    private String adminid;

    @Column(name = "admin_role")
    private String role;
    @Column(nullable = false,name = "password")
    private String password;

    public AdminEntity() {
    }

    public AdminEntity(String adminid, String role, String password) {
        this.adminid = adminid;
        this.role = role;
        this.password = password;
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