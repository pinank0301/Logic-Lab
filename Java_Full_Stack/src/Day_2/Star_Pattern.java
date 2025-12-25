//Print Pattern (Loops)
//
//Topic: Loops
//Task: Print the following pattern for n=4:
//
//
//
//*
//* *
//* * *
//* * * *


package Day_2;

public class Star_Pattern {

	public static void main(String[] args) {
		int n = 4;
		for(int i=1; i<=n; i++) {
			for(int j=1; j<=i; j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
