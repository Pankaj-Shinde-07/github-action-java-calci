package in.pankaj.calculator;

import org.springframework.stereotype.Component;

@Component
public class Calculator {

	public int add(int a, int b) {return a+b;}
	public int subtract(int a, int b) {return a-b;}
	public int multiply(int a, int b) {return a*b;}
	
	public double divide(int a, int b) {
		if(b==0) {
			throw new ArithmeticException("cannot divide by zero");
		}
		return (double)a/b;
	}
	
	public int modulus(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot perform modulus by zero");
        }
        return a % b;
    }

}
