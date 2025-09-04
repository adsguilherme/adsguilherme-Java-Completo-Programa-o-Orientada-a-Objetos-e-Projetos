// github.com/devsuperior/aulao002

package secao10exerciciopropostolist;

import secao10exerciciopropostolist.entities.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class ProgramEmployee {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc  = new Scanner(System.in);

        List<Employee> list = new ArrayList<>();

        System.out.println("How many emplyees will be registered? ");
        int N = sc.nextInt();

        for (int i = 0; i < N; i++) {
            System.out.println();
            System.out.println("Employee #" + (i + 1 ) + ":");
            System.out.print("Id: ");
            Integer id = sc.nextInt();

            // Condição para não permitir o usuário informar um id repetido.
            while (hasId(list, id)) {
                System.out.println("Id already taken! Try again: ");
                id = sc.nextInt();
            }

            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Salary: ");
            Double salary = sc.nextDouble();

            Employee emp = new Employee(id, name, salary);

            list.add(emp);
        }

        System.out.println();
        System.out.println("Enter the employee id that will have salary increase : ");
        int idSalary = sc.nextInt();

       // Integer pos = position(list, idSalary); // 1a forma de realizar a busca
        Employee emp = list.stream().filter(x -> x.getId() == idSalary).findFirst().orElse(null); // 2a forma de realizar a busca

        //if (pos == null) {
        if (emp == null) {
            System.out.println("This id does not exist!");
        }
        else {
            System.out.println("Enter the percentage: ");
            double percent = sc.nextDouble();
            //list.get(pos).increaseSalary(percent);
            emp.increaseSalary(percent);
        }

        System.out.println();
        System.out.println("List of employees: ");
//        for (Employee emp : list) {
//            System.out.println(emp);
//        }
        for (Employee e : list) {
            System.out.println(e);
        }

        sc.close();
    }

    public static Integer position(List<Employee> list, int id) {
        for (int i = 0; i < list.size(); i++) {
            // Se o elemento da lista na posição i { list.get(i) }, peguei o id { .getId() } e se o id for igual do argumento { int id } significa que encontrei o id.
            if (list.get(i).getId() == id) {
                return i;
            }
        }
        // Usando public Integer fica return null;
        // Usando public int fica return -1;
        return null;
    }

    public static boolean hasId(List<Employee> list, int id) {
        Employee emp = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        return emp != null;
    }
}
