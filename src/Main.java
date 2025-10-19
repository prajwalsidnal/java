class Employee {
    String name;
    int id;
    double salary;

    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', id=" + id + ", salary=" + salary + "}";
    }
}

class Manager extends Employee {
    String department;

    public Manager(String name, int id, double salary, String department) {
        super(name, id, salary);
        this.department = department;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Department: " + department);
    }

    @Override
    public String toString() {
        return "Manager{name='" + name + "', id=" + id + ", salary=" + salary + ", department='" + department + "'}";
    }
}

class Developer extends Employee {
    String programmingLanguage;

    public Developer(String name, int id, double salary, String programmingLanguage) {
        super(name, id, salary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Programming Language: " + programmingLanguage);
    }

    @Override
    public String toString() {
        return "Developer{name='" + name + "', id=" + id + ", salary=" + salary + ", programmingLanguage='" + programmingLanguage + "'}";
    }
}

public class Main {
    public static void main(String[] args) {
        Employee[] arr = new Employee[2];
        arr[0] = new Manager("Prajwal", 81, 87928, "AI");
        arr[1] = new Developer("Jayasing", 72, 90474, "Java");

        for (Employee obj : arr) {
            obj.displayDetails();
            System.out.println();
        }
    }
}