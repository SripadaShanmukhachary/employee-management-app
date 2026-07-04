public class Employee {
    String name;
    int age;
    double salary;
    boolean isEmployed;

    public Employee(String name, int age, double salary, boolean isEmployed) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.isEmployed = isEmployed;
    }

    public void giveRaise(double amount) {
        salary = salary + amount;
        System.out.println(name + " got a raise! New salary: " + salary);
    }

    // Returns a value instead of just printing
    public double calculateBonus() {
        if (salary > 50000) {
            return salary * 0.10; // 10% bonus for high earners
        } else {
            return salary * 0.05; // 5% bonus for others
        }
    }

    public boolean isHighEarner() {
    return salary > 55000;
    }


    // toString - every real Java class has this
    // Java calls this automatically when you print an object
    public String toString() {
        return "Employee{name=" + name + 
               ", age=" + age + 
               ", salary=" + salary + 
               ", employed=" + isEmployed + "}";
    }
}