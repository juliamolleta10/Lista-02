package Exercicio17;

import java.util.Scanner;

public class Ex17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);

		System.out.println("informe sua idade");
		int num3= receba.nextInt();
		
		if (num3 < 18) {
			System.out.println("menor de idade");
		} else if (num3 >= 18 && num3 < 60) {
			System.out.println("maior ou igual 18 e menor que 60");
		} else if (num3 >= 60) {
			System.out.println("maior que 60");
		}
	}
		
}							