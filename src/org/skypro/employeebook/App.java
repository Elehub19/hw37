package org.skypro.employeebook;

public class App {

    public static void main(String[] args) {

        EmployeeBook book = new EmployeeBook();

        System.out.println(book.addEmployee(new Employee("Иван Иванов", 1, 100)));
        System.out.println(book.addEmployee(new Employee("Петр Петров", 2, 200)));
        System.out.println(book.addEmployee(new Employee("Сергей Сергеев", 3, 300)));
        System.out.println(book.addEmployee(new Employee("Анна Смирнова", 4, 400)));
        System.out.println(book.addEmployee(new Employee("Мария Орлова", 5, 250)));
        System.out.println(book.addEmployee(new Employee("Дмитрий Кузнецов", 1, 120)));
        System.out.println(book.addEmployee(new Employee("Елена Соколова", 2, 180)));
        System.out.println(book.addEmployee(new Employee("Алексей Волков", 3, 350)));
        System.out.println(book.addEmployee(new Employee("Ольга Попова", 4, 430)));
        System.out.println(book.addEmployee(new Employee("Николай Морозов", 5, 90)));

        System.out.println(book.addEmployee(new Employee("Лишний Сотрудник", 1, 100)));

        System.out.println();
        System.out.println("Все сотрудники:");
        book.printAllEmployees();

        System.out.println();
        System.out.println("Средняя зарплата:");
        System.out.println(book.getAverageSalary());

        System.out.println();
        System.out.println("Налоги PROPORTIONAL:");
        book.printTaxes("PROPORTIONAL");

        System.out.println();
        System.out.println("Налоги PROGRESSIVE:");
        book.printTaxes("PROGRESSIVE");

        System.out.println();
        System.out.println("Индексация зарплаты отдела 1 на 10%");
        book.indexSalary(1, 10);
        book.printAllEmployees();

        System.out.println();
        System.out.println("Первый сотрудник отдела 3 с зарплатой больше 250:");
        book.findFirstEmployeeWithSalaryGreater(3, 250);

        System.out.println();
        System.out.println("Первые 3 сотрудника с зарплатой меньше 200:");
        book.printEmployeesWithSalaryLess(200, 3);

        System.out.println();
        System.out.println("Проверка containsEmployee:");

        Employee testEmployee = new Employee("Тест", 1, 300);

        System.out.println(book.containsEmployee(testEmployee));

        System.out.println();
        System.out.println("Поиск по id:");
        System.out.println(book.getEmployeeById(3));
        System.out.println(book.getEmployeeById(100));
    }
}
