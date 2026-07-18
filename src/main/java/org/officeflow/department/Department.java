package org.officeflow.department;

import org.officeflow.laptop.Laptop;

public class Department {
    public Department(Laptop laptop){
        this.laptop=laptop;
    }
    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public Laptop getLaptop() {
        return laptop;
    }

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }

    private String departmentName;
    private String floor;
    private Laptop laptop;

    public void displayDepartment(){
        System.out.println("*********Department***********");
        System.out.println("Department : " + this.departmentName + " Floor: " + this.floor);
        laptop.displayLaptop();
    }

}
