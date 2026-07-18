package org.officeflow.employee;

import org.officeflow.department.Department;

public class Employee {
    public Employee(Department department){
        this.department=department;
    }
    private String employeeName;
    private String employeeId;

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    private Department department;

    public void displayEmployee(){
        System.out.println("********Employee*************");
        System.out.println("Employee Name : " + this.employeeName + "Employee Id : " + this.employeeId);
        this.department.displayDepartment();
    }

}
