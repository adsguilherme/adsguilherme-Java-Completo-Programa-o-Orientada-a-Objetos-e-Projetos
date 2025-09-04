package secao13enumeracoesecomposicao;

import secao13enumeracoesecomposicao.entities.composition1.DepartamentComposition1;
import secao13enumeracoesecomposicao.entities.composition1.HourContractComposition1;
import secao13enumeracoesecomposicao.entities.composition1.WorkerCompositition1;
import secao13enumeracoesecomposicao.entities.enums.WorkerLevelComposition1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Scanner;
import java.util.Date;

public class ProgramComposition1 {

    public static void main(String[] args) throws ParseException {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.print("Enter department's name: ");
        String departmentName = sc.nextLine();
        System.out.println("# Enter worker data #");
        System.out.print("Name: ");
        String workerName = sc.nextLine();
        System.out.print("Level: ");
        String workerLevel = sc.nextLine();
        System.out.print("Base salary: ");
        double baseSalary = sc.nextDouble();
        WorkerCompositition1 worker = new WorkerCompositition1(workerName, WorkerLevelComposition1.valueOf(workerLevel), baseSalary, new DepartamentComposition1(departmentName));

        System.out.println("How many contracts to this worker? ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter contract # " + i + "data: ");
            System.out.print("Date (DD/MM/YYY): ");
            Date contractDate = sdf.parse(sc.next());
            System.out.print("Value per hour: ");
            double valuePerHour = sc.nextDouble();
            System.out.print("Durations (hours): ");
            int hours = sc.nextInt();
            HourContractComposition1 contractComposition1 = new HourContractComposition1(contractDate, valuePerHour, hours);
            worker.addContract(contractComposition1);
        }

        System.out.println();

        System.out.print("Enter month and year to calculate income (MM/YYYY): ");
        String monthAndYear = sc.next();
        int month = Integer.parseInt(monthAndYear.substring(0, 2));
        int year = Integer.parseInt(monthAndYear.substring(3));

        System.out.println("Name: " + worker.getName());
        System.out.println("Departament: " + worker.getDepartament().getName());
        System.out.println("Income for " + monthAndYear + ": " + String.format("%.2f", worker.income(year, month)));

        sc.close();
    }
}
