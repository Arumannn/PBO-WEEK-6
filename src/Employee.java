public class Employee extends Sortable{
    private String name;
    private double salary;
    private int hireday;
    private int hiremonth;
    private int hireyear;
    public Employee(String n, double s, int day, int month, int year){
        name = n;
        salary = s;
        hireday = day;
        hiremonth = month;
        hireyear = year;
    }

    public int compare(Sortable b){
        Employee eb = (Employee) b;
        if (salary<eb.salary) return -1;
        if (salary>eb.salary) return +1;
        return 0;
    }

    public void print(){
        System.out.println(name + " " + salary + " " + hireYear() + " " + hireMonth() + " " + hireDay());

    }
    public void raieSalary(double byPercent){
        salary *= 1 + byPercent / 100;
        // System.out.println();
    }

    public int hireYear(){
        return hireyear;
    }
    
    public int hireMonth(){
        return hiremonth;
    }
    
    public int hireDay(){
        return hireday;
    }

    @Override
    public String toString(){
        return "\n Employee[Name =" + name + ", salary " + salary + " ]" ;
    }
}
