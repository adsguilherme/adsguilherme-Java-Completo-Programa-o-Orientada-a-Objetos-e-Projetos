package secao13enumeracoesecomposicao.entities.composition1;

import secao13enumeracoesecomposicao.entities.enums.WorkerLevelComposition1;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class WorkerCompositition1 {

    private String name;
    private WorkerLevelComposition1 level;
    private Double baseSalary;

    private DepartamentComposition1 departament;
    private List<HourContractComposition1> contracts = new ArrayList<>();

    public WorkerCompositition1() {
    }

    public WorkerCompositition1(String name, WorkerLevelComposition1 level, Double baseSalary, DepartamentComposition1 departament) {
        this.name = name;
        this.level = level;
        this.baseSalary = baseSalary;
        this.departament = departament;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public WorkerLevelComposition1 getLevel() {
        return level;
    }

    public void setLevel(WorkerLevelComposition1 level) {
        this.level = level;
    }

    public Double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public DepartamentComposition1 getDepartament() {
        return departament;
    }

    public void setDepartament(DepartamentComposition1 departament) {
        this.departament = departament;
    }

    public List<HourContractComposition1> getContracts() {
        return contracts;
    }

//    public void setContracts(List<HourContractCompostion1> contracts) {
//        this.contracts = contracts;
//    }

    public void addContract(HourContractComposition1 contract) {
        contracts.add(contract);
    }

    public void removeContract(HourContractComposition1 contract) {
        contracts.remove(contract);
    }

    public double income(int year, int month) {
        double sum = baseSalary;
        Calendar cal = Calendar.getInstance();
        for (HourContractComposition1 c : contracts) { // ForEach = para cada contrato c na lista de contratos. Vou validar se esse contrato c é desse ano e desse mês, caso ele seja iremos acrescentar o valor desse contrato na soma (sum).
            cal.setTime(c.getDate());
            int c_year = cal.get(Calendar.YEAR);
            int c_month = 1 + cal.get(Calendar.MONTH);
            if (year == c_year && month == c_month) {
                sum += c.totalValue();
            }
        }
        return sum;
    }
}
