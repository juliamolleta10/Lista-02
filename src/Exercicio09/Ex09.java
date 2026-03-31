package Exercicio09;

import java.util.Scanner;

public class Ex09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);
		int num1;
		int num2;
		
		System.out.println("digite dois numero");
		num1=receba.nextInt();
		num2=receba.nextInt();
		
		if (num1>num2) {
			System.out.println("qual deles é maior      "+num1);
		}else {
			System.out.println("qual deles é maior     "+num2);
			
		
		}
		
		
		
		
	}

}
