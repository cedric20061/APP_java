package tableau;

import java.util.Random;
import java.util.Scanner;

public class Exo2 {
	public static void main(String[] args) {
		int valMystere = Math.abs(new Random().nextInt()) % 1000;
		int borneInf = 0, borneSup = 999;
		int nbCoupsJoues = 0;
		int valSaisie = 0;
		Scanner sc = new Scanner(System.in);
		while(valSaisie != valMystere) {
			System.out.print("Entrez une valeur comprise entre " + borneInf + " et " + borneSup + " :");
			valSaisie = sc.nextInt();
			nbCoupsJoues++;
			if(valSaisie < valMystere) {
				System.out.println("Plus grand!");
			}
			else if(valSaisie > valMystere) {
				System.out.println("Plus petit!");
			}
		}
		System.out.println("Bravo ! Vous avez trouv� la valeur myst�re en " + nbCoupsJoues + " coups !");
		sc.close();
	}
}
