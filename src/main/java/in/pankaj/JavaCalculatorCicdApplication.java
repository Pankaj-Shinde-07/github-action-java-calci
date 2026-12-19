package in.pankaj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.pankaj.calculator.Calculator;

@SpringBootApplication
public class JavaCalculatorCicdApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(JavaCalculatorCicdApplication.class, args);
		
		Calculator bean = run.getBean(Calculator.class);
		
		System.out.println("Java Calculator");
		
		System.out.println("Addition: " + bean.add(10, 5));
        System.out.println("Subtraction: " + bean.subtract(10, 5));
        System.out.println("Multiplication: " + bean.multiply(10, 5));
        System.out.println("Division: " + bean.divide(10, 5));
        System.out.println("Modulus: " + bean.modulus(10, 3));

	}

}
