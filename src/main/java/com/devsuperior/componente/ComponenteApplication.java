package com.devsuperior.componente;

import com.devsuperior.componente.entities.Employee;
import com.devsuperior.componente.services.SalaryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ComponenteApplication implements CommandLineRunner {

	private SalaryService salaryService;

	public ComponenteApplication(SalaryService salaryService) {
		this.salaryService = salaryService;
	}

	public static void main(String[] args) {
		SpringApplication.run(ComponenteApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Employee employee = new Employee("Leonor", 4000);
		IO.println(salaryService.netSalary(employee));
	}
}
