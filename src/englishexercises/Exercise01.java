package englishexercises;

import java.util.Scanner;

public class Exercise01 {

	public static void main(String[] args) {
		
		//Create the Scanner
		
		Scanner sc = new Scanner(System.in);
		
		//Create the variables
		
		double precio;
		double impuesto;
		double nuevoPrecio;
		
		//Show the title
		
		System.out.println("Programa para calcular el nuevo precio con impuesto");
		
		//Question the original cost 
		
		System.out.println("Ingrese el precio original:");
		precio = sc.nextDouble();
		
		//Question the tax
		
		System.out.println("Ingrese el porcentaje de impuesto (%)");
		impuesto = sc.nextDouble();
		
		//Calculate
		
		nuevoPrecio = precio * (1 + impuesto / 100);
		
		//Show the new price
		
		System.out.println("El nuevo precio es: " + nuevoPrecio);
	}
}