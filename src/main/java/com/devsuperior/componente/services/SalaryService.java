package com.devsuperior.componente.services;


import com.devsuperior.componente.entities.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaryService {

    @Autowired
    private PensionService pensionService;
    @Autowired
    private GeralTaxService geralTaxService;

    public double netSalary(Employee employee){

        double salary = employee.getGrossSalary();

        return employee.getGrossSalary()
                - geralTaxService.tax(salary)
                - pensionService.discount(salary);
    }
}
