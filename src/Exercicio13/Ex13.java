package Exercicio13;

import java.util.Scanner;

public class Ex13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);
		int num1;
        int num2; 
        
       
		System.out.println("digite sua nota");
		num1=receba.nextInt();
		
		if (num1 >= 7) {
			System.out.println("aprovado");
		}else if( num1 >=5) {
			System.out.println("recuperação");
		}else if( num1 <5) {
			System.out.println("reprovado");
	}

}
}