package secao18interfaces3.entities;

public class EmployeeInterfaceComparable2 implements Comparable<EmployeeInterfaceComparable2> {

    private String name;
    private Double salary;

    public EmployeeInterfaceComparable2(String name, Double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    // Comparando por nome
    @Override
    public int compareTo(EmployeeInterfaceComparable2 other) { // compareTo compara um objeto com outro
        return name.compareTo(other.getName()); // Caso queira que a listagem fique decrescente pasta passar -name.compareTo(other.getName());
    }

    // Comparando por salário
//    @Override
//    public int compareTo(EmployeeInterfaceComparable2 other) {
//        return salary.compareTo(other.getSalary()); // Caso queira que a listagem fique decrescente pasta passar -salary.compareTo(other.getSalary());
//    }
}
