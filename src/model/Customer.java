/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author USER
 */
public class Customer {
    private String id;
    private String name;
    private String nic;
    private int contact;

    public Customer() {
    }

    public Customer(String id, String name, String nic, int contact) {
        this.id = id;
        this.name = name;
        this.nic = nic;
        this.contact = contact;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNic() {
        return nic;
    }

    public void setNic(String nic) {
        this.nic = nic;
    }

    public int getContact() {
        return contact;
    }

    public void setContact(int contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return "Customer{" + "id=" + id + ", name=" + name + ", nic=" + nic + ", contact=" + contact + '}';
    }
    
    
}
