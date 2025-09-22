package tableau;

import java.util.Scanner;

public class ExoS1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		int[] t = new int[10];
		int pos = 0, neg = 0;
		System.out.println("Vous devez remplie un tableau de 10 éléments avec des entiers commpris entre -100 et 100 inclus");
		for(int i=0; i<10; i++) {
			System.out.print("Entrez un nombre entre -100 et 100: ");
			t[i] = sc.nextInt();
			while(t[i]<-100 || t[i]>100) {
				System.out.print("Mauvaise entrer!!  Le nombre doit être compris entre -100 et 100: ");
				t[i] = sc.nextInt();
			}
			if(t[i] > 0)
				pos++;
			if(t[i] < 0)
				neg++;
		}
		
		int[] tPos = new int[pos], tNeg = new int[neg];
		int j=0, k=0;
		for(int i=0; i<10; i++) {
			if(t[i]>0) {
				tPos[j] = t[i];
				j++;
			}
			if(t[i]<0) {
				tNeg[k] = t[i];
				k++;
			}
		}
		System.out.println("========TPOS========");
		displayIntTable(tPos, j);
		System.out.println("========TNeg========");
		displayIntTable(tNeg, k);
		
		sc.close();
	}
	
	public static void displayIntTable(int[] tab, int dim) {
		System.out.print("|");
		for(int i=0; i<dim; i++) {
			System.out.print(tab[i]);
			if(i != dim-1) {
				System.out.print(", ");
			}
		}
		System.out.print("|\n");
	}
}
