import java.util.Arrays;

public class EmployeeTest {
    public static void main(String[] args){
        Employee[] staff = new Employee[3];
        staff[0] = new Employee("Anotino Rossi", 4000000, 1, 10, 1989);
        staff[1] = new Employee("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[2] = new Employee("Isabel Vidal", 9000000, 1, 11, 1993);
        int i;
        for (i = 0; i < 3; i++) staff[i].raieSalary(5);
        for (i = 0; i < 3; i++) staff[i].print();
        System.out.println("====================================================");
        Sortable.shell_sort(staff);
        System.out.println(Arrays.toString(staff));
    }
}
