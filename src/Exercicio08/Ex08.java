package Exercicio08;

import java.util.Scanner;

public class Ex08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner receba = new Scanner(System.in);
		int num;
		
		System.out.println("digite um numero");
		num=receba.nextInt();
		
		if( num >= 0 ) {
			System.out.println("positivo");
		}else {
			System.out.println("negativo");
		}

	}

}
