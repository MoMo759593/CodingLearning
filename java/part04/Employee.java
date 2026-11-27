package part04;

public class Employee {
    String name;
    int age;
    double salary;

    public Employee(){
        this("无名",0,0.0);
    }
    public Employee(String name){
        this(name,0,0.0);
    }
    public Employee(String name, int age, double salary){
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String getName(){return name;}
    public void setName(String name){this.name = name;}

    public double computeSalary(int hours, double rate){
        return salary + hours * rate;
    }

    public static void main(String[] args){
        Employee e1 = new Employee();
        Employee e2 = new Employee("李明");
        Employee e3 = new Employee("李清泉",28,8000.00);
        System.out.println(e3.name + " 工资 = " + e3.computeSalary(10,50.0));
    }
}
