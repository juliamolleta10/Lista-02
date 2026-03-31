package Exercicio12;

import java.util.Scanner;

public class Ex12 {

	public static void main(String[] args) {
	
		
		Scanner receba = new Scanner(System.in);
		int idade;
		
		
		System.out.println("digite sua idade");
		
		int num= receba.nextInt();
		if (num<12) {
			System.out.println("criança");
		}else if (num >12) {
			System.out.println("adolescente");
		}else if  (num >= 18) {
			System.out.println("adulto");
			
			
			
		}
	
	
	
	
	
}
}

