package com.Employee_8;



public class EmployeeController {

    EmployeeService service =
            new EmployeeService();

    public void save(Employee e) {
        service.save(e);
    }

    public void displayAll() {
        service.displayAll();
    }

    public void getById(int id) {
        service.getById(id);
    }

    public void updateSalary(int id, double sal) {
        service.updateSalary(id, sal);
    }

    public void deleteEmployee(int id) {
        service.deleteEmployee(id);
    }
}
