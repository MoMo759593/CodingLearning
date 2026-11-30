package part07;

public class PersonEmployee {
    static class Person{
        public String name;
        public int age;
        public Person(){}
        public Person(String name,int age){
            this.name = name;
            this.age = age;
        }
        public void sayHello(){
            System.out.println("My name is " + name);
        }
    }
    
    static class Employee extends Person{
        public double salary;
        public Employee(){}
        public Employee(String name,int age,double salary){
            super(name,age);
            this.salary = salary;
        }
        public double computeSalary(int hours,double rate){
            return this.salary + hours * rate;
        }
    }
    
    public static void main(String[] args){
        var emp = new Employee("刘明",30,500);
        System.out.println(emp.name);
        emp.sayHello();
        System.out.println(emp.computeSalary(10,50.0));
        Person p = emp;
        p.sayHello();
    }
}
