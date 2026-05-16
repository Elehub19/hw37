package org.skypro.employeebook;

public class EmployeeBook {

    private final Employee[] employees = new Employee[10];

    public boolean addEmployee(Employee employee) {

        for (int i = 0; i < employees.length; i++) {

            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }

        return false;
    }

    public void printAllEmployees() {

        for (Employee employee : employees) {

            if (employee != null) {
                System.out.println(employee);
            }
        }
    }

    public double getAverageSalary() {

        int sum = 0;
        int count = 0;

        for (Employee employee : employees) {

            if (employee == null) {
                break;
            }

            sum += employee.getSalary();
            count++;
        }

        if (count == 0) {
            return 0;
        }

        return (double) sum / count;
    }

    public void printTaxes(String type) {

        switch (type) {

            case "PROPORTIONAL":

                for (Employee employee : employees) {

                    if (employee != null) {
                        double tax = employee.getSalary() * 0.13;
                        System.out.println(employee.getFullName() + ": налог = " + tax);
                    }
                }

                break;

            case "PROGRESSIVE":

                for (Employee employee : employees) {

                    if (employee != null) {

                        double taxRate;

                        if (employee.getSalary() <= 150) {
                            taxRate = 0.13;
                        } else if (employee.getSalary() <= 350) {
                            taxRate = 0.17;
                        } else {
                            taxRate = 0.21;
                        }

                        double tax = employee.getSalary() * taxRate;

                        System.out.println(employee.getFullName() + ": налог = " + tax);
                    }
                }

                break;

            default:
                System.out.println("Неизвестный тип налога");
        }
    }

    public void indexSalary(int department, int percent) {

        for (Employee employee : employees) {

            if (employee == null) {
                continue;
            }

            if (employee.getDepartment() != department) {
                continue;
            }

            int newSalary = employee.getSalary() +
                    employee.getSalary() * percent / 100;

            employee.setSalary(newSalary);
        }
    }

    public void findFirstEmployeeWithSalaryGreater(int department, int salary) {

        for (int i = 0; i < employees.length; i++) {

            Employee employee = employees[i];

            if (employee == null) {
                continue;
            }

            if (employee.getDepartment() == department &&
                    employee.getSalary() > salary) {

                System.out.println("Номер в списке: " + i);
                employee.printShortInfo();
                break;
            }
        }
    }

    public void printEmployeesWithSalaryLess(int wage, int employeeNumber) {

        int index = 0;
        int found = 0;

        while (index < employees.length) {

            Employee employee = employees[index];

            if (employee != null && employee.getSalary() < wage) {

                employee.printShortInfo();
                found++;

                if (found >= employeeNumber) {
                    break;
                }
            }

            index++;
        }
    }

    public boolean containsEmployee(Employee employeeToFind) {

        for (Employee employee : employees) {

            if (employee != null && employee.equals(employeeToFind)) {
                return true;
            }
        }

        return false;
    }

    public Employee getEmployeeById(int id) {

        for (Employee employee : employees) {

            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }

        return null;
    }
}
