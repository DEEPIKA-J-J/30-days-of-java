class Employee{
    int id;
    String name;
    double salary;
    int age;

    public Employee(){
        System.out.println("Employee object is created!!");
    }
    Employee(int i,String n,double s, int d){
        id =i;
        name =  n;
        salary = s;
        age = d;
    }
    public void display()
    {
         System.out.println("Name:"+name);
         System.out.println("Age:"+age);
         System.out.println("ID:"+id);
         System.out.println("Salary:"+salary);
    }
}

public class Constructor{
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(2,"Raj",50000,23);
        e1.display();
        e2.display();
    }
}