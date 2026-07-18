package org.officeflow.app;

import org.officeflow.config.AppConfig;
import org.officeflow.employee.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Employee employee = context.getBean(Employee.class );
        employee.getDepartment().setDepartmentName("Engineering");
        employee.getDepartment().setFloor("5");
        employee.getDepartment().getLaptop().setBrand("Lenovo");
        employee.getDepartment().getLaptop().setRAM("16 GB");
        employee.getDepartment().getLaptop().setProcessor("Intel Core i");
        employee.setEmployeeId("9989");
        employee.setEmployeeName("Unzala");
        employee.displayEmployee();

    }
}

