package Exercicio11;

import java.util.Scanner;

public class Ex11 {

	public static void main(String[] args) {
	
		Scanner receba = new Scanner(System.in);
		int num1;
		int num2;
		
		System.out.println("informe um numero");
	
		int num= receba.nextInt();
		if (num<10) {
			System.out.println("pequeno");
		}else if (num <=50) {
			System.out.println("medio");
		}else {
			System.out.println("grande");
			
			
			
		}
	
	
	
	
	
}
}