package tableau;

import java.util.Scanner;

public class Exo3 {
	public static void main(String[] args) {
		int [] tab;
		int max, min;
		int somme = 0;
		int cpt = 0;
		double moyenne = 0;
		tab = new int [10];
		Scanner sc = new Scanner(System.in);
		System.out.println("Saisie des 10 �l�ments entier positifs du tableau :");
		for (int i = 0; i < 10; i++) {
			do {
				System.out.print("tab[" + i + "] = ");
				tab[i] = sc.nextInt();
			} while (tab[i] < 0);
		}
		sc.close();
		min = max = tab[0];
		System.out.println("Affichage des �l�ments ayant une valeur paire :");
		for (int i = 0; i < tab.length; i++) {
			if (tab[i] % 2 == 0) {
				System.out.println("==> " + tab[i]);
				if (max < tab[i]) {
					max = tab[i];
				}
				if(min > tab[i]) {
					min = tab[i];
				}
				
				somme += tab[i];
				cpt++;
			}
		}
		if (cpt > 0) {
			moyenne = somme / (double)cpt;
			System.out.println("Le min pair vaut " + min);
			System.out.println("Le max pair vaut " + max);
			System.out.println("La moyenne des valeurs paires vaut " + moyenne);
		}
		else {
			System.out.println("Aucune valeur paire dans le tableau !");
		}
	}
}
