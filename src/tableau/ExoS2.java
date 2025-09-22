package tableau;

import java.util.Scanner;
public class ExoS2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char[][] tab = new char[10][10];
		for(int i=0; i<10; i++) {
			for(int j=0; j<10; j++) {
				tab[i][j] = 'O';
			}
		}
		
		int line=0, colonne=0;
		System.out.print("Ligne = ");
		line = sc.nextInt();
		System.out.print("Colonne = ");
		colonne = sc.nextInt();
		
		for(int i=0; i<10; i++) {
			tab[line][i] = 'L';
			tab[i][colonne] = 'C';
		}
		tab[line][colonne] = 'X';
		
		display2DTable(tab);
	}
	
	public static void display2DTable(char[][] tab) {
	    int rows = tab.length;
	    int cols = tab[0].length;

	    // Construire une ligne horizontale (bord supérieur/inférieur)
	    String horizontal = "+";
	    for (int j = 0; j < cols; j++) {
	        horizontal += "---+";
	    }

	    // Affichage du tableau
	    for (int i = 0; i < rows; i++) {
	        System.out.println(horizontal); // Ligne du dessus
	        for (int j = 0; j < cols; j++) {
	            System.out.print("| " + tab[i][j] + " ");
	        }
	        System.out.println("|");       // Bord droit
	    }
	    System.out.println(horizontal);     // Dernière ligne
	}

}
