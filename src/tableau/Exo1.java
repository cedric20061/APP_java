package tableau;

import java.util.Scanner;

public class Exo1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] tab = new int[10];
		int somme = 0;
		for(int i=0; i<10; i++) {
			System.out.println("Entrez la valeur n°" + (i+1));
			tab[i] = sc.nextInt();
			somme += tab[i];
		}
		float moyenne = (float) somme/10;
		System.out.println("La somme des valeurs entrer est : " + somme + " et la moyenne est: " + moyenne);
		sc.close();
	}
}
