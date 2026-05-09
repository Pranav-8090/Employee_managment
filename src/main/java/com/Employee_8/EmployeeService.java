package com.Employee_8;


public class EmployeeService {

    EmployeeDAO dao = new EmployeeDAO();

    public void save(Employee e) {
        dao.save(e);
    }

    public void displayAll() {
        dao.displayAll();
    }

    public void getById(int id) {
        dao.getById(id);
    }

    public void updateSalary(int id, double sal) {
        dao.updateSalary(id, sal);
    }

    public void deleteEmployee(int id) {
        dao.deleteEmployee(id);
    }
}