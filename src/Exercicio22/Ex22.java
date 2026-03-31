package Exercicio22;

import java.util.Scanner;

public class Ex22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);
		
		System.out.println("digite sua nota e frequencia");
		int num1=receba.nextInt();
		int num2=receba.nextInt();
		
		if (num1 >=7 && num2 >=75) {
			System.out.println("aprovado");
			
		}else {
			if (num1 <7 && num2 <75) {
				System.out.println("reprovado");
			}
			
		}
		
		
		
	}

}
