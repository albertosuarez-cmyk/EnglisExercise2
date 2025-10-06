package englishexercises;

import java.util.Scanner;

public class Exercise04 {

	public static void main(String[] args) {
		
		// Create Scanner
		
		Scanner sc = new Scanner(System.in);
		
		//Create variables
		
		double libras;
		double kilos;
		
		//Question the number of libras and save the number
		
		System.out.println("¿Cual es el total de libras?");
		libras = sc.nextDouble();
		
		//Calculate
		
		kilos = (libras / 2.2);
		
		//Show the calculate
		
		System.out.println("En total son " + kilos + " kilos.");
	}

}
