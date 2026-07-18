package org.officeflow.config;

import org.officeflow.department.Department;
import org.officeflow.employee.Employee;
import org.officeflow.laptop.Laptop;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public Department department(Laptop laptop){
        return new Department(laptop);
    }
    @Bean
    public Employee employee(Department department){
        return new Employee(department);
    }
    @Bean
    public Laptop laptop(){
        return new Laptop();
    }
}
