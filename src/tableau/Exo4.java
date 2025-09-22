package tableau;

import java.util.Scanner;

public class Exo4 {
	public static void main(String[] args) {
		int[] prices = new int[4];
		int[][] sellsStats = new int[5][4];
		Scanner sc = new Scanner(System.in);
		
		for(int i=0; i<4; i++) {
			System.out.println("Statistiques relatives au modèle de PC " + (i+1));
			System.out.print("Prix du modele: ");
			prices[i] = sc.nextInt();
			for(int j=0; j<5; j++) {
				System.out.println("Nombre de vente vendeur " + (j+1));
				sellsStats[j][i] = sc.nextInt();
			}
		}
		
		System.out.println("Total des ventes par modèles et chiffre d'affaire");
		int somme = 0;
		for(int i=0; i<4; i++) {
			somme = 0;
			for(int j=0; j<5; j++) {
				somme += sellsStats[j][i];
			}
			System.out.println("Modèle " + (i+1) + ": " + somme +" exemplaires");
			System.out.println("Prix unitaire: " + prices[i] +"€");
			System.out.println("Prix total: " + (prices[i]*somme) + "€");
		}
		
		 // --- Affichage du tableau récapitulatif ---
        System.out.println("\n=================== FACTURE RÉCAPITULATIVE ===================");
        System.out.printf("%-10s %-15s %-15s %-15s%n", "Modèle", "Prix Unitaire", "Qté Vendue", "Chiffre d'Affaires");
        System.out.println("---------------------------------------------------------------");
        int totalCA = 0;
        for (int i = 0; i < 4; i++) {
            somme = 0;
            for (int j = 0; j < 5; j++) {
                somme += sellsStats[j][i];
            }
            int chiffreAffaire = prices[i] * somme;
            totalCA += chiffreAffaire;
            System.out.printf("%-10s %-15d %-15d %-15d%n",
                    "PC-" + (i + 1), prices[i], somme, chiffreAffaire);
        }
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-10s %-15s %-15s %-15d%n", "", "", "TOTAL (€)", totalCA);

        sc.close();
		sc.close();
	}
}
