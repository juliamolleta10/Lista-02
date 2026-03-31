package Exercicio05;

import java.util.Scanner;

public class Ex05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//declaracao das variaveis 
		int num;
		Scanner receba= new Scanner(System.in);
		
		System.out.println("digite a temperatura");
		num=receba.nextInt();
		
		if(num<=30) {
			System.out.println("igual a 30");
		}else {
			System.out.println("maior que 30");
		}
		
		
	}

}
