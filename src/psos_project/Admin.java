/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

/**
 *
 * @author ASUS TUF
 */
public class Admin extends User {

    private int adminLevel;

    public Admin(String userId, String name, String phone, String email, String password, int adminLevel) {
        super(userId, name, phone, email, password);
        this.role = "Admin";
        this.adminLevel = adminLevel;
    }

    @Override
    public String getRole() {
        return role;
    }

    public int getAdminLevel() {
        return adminLevel;
    }

    public void setAdminLevel(int adminLevel) {
        this.adminLevel = adminLevel;
    }

}
