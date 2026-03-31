package Exercicio06;

import java.util.Scanner;

public class Ex06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba= new Scanner(System.in);
		
		int n= receba.nextInt();
		
		if( n%2==0) {
			System.out.println("par");
		}else {
			System.out.println("impar");
		}
	}

}
