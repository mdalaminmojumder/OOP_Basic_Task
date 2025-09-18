class Employee1 {
    String name, jobTitle;
    double salary;

    Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    void updateSalary(double amount) {
        salary += amount;
    }

    public static void main(String[] args) {
        Employee e = new Employee("John", "Developer", 50000);
        System.out.println("Before Update: " + e.salary);
        e.updateSalary(5000);
        System.out.println("After Update: " + e.salary);
    }
}
