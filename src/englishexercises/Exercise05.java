package englishexercises;

import java.util.Scanner;

public class Exercise05 {

	public static void main(String[] args) {
		
		//Create Scanner
		
		Scanner sc = new Scanner(System.in);
		
		//Create variables
		
		double peso;
		double altura;
		double imc;
		
		//Question
		
		System.out.println("¿Cuanto pesas? (KG)");
		peso = sc.nextDouble();
		
		System.out.println("Cual es tu altura) (M)");
		altura = sc.nextDouble();
		
		//Calculate
		
		imc = (peso / (altura * altura));
		
		//Show the answer
		
		System.out.println("Tu IMC es de " + imc);

	}

}
