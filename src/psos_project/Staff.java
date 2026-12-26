/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psos_project;

/**
 *
 * @author ASUS TUF
 */
public class Staff extends User {

    private String position;

    public Staff(String userId, String name, String phone, String email, String password, String position) {
        super(userId, name, phone, email, password);
        this.role = "Staff";
        this.position = position;
    }

    @Override
    public String getRole() {
        return role;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

}
