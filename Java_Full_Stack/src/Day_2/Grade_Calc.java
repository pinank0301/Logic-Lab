//Student Grade Calculator
//
//Topic: Control Flow
//Task: Read marks of 5 subjects, calculate percentage, and assign grade:
//
//A: ≥90
//B: ≥75
//C: ≥60
//D: ≥40
//F: <40
//Example Input: 80 90 85 70 75
//Expected Output:
//Percentage = 80.0
//Grade = B


package Day_2;

public class Grade_Calc {

	public static void main(String[] args) {
		int marks [] = {80, 90, 85, 70, 75};
		int total = 0;
		
		for(int i=0; i < marks.length; i++)
		{
			total += marks[i]; 	
		}
		double per = total / marks.length;
		if(per >= 90) {
			System.out.println("Grade A : " + per);
		}
		else if(per >= 75) {
			System.out.println("Grade B : " + per);
		}
		else if(per >= 60) {
			System.out.println("Grade C : " + per);
		}
		else if(per >= 40) {
			System.out.println("Grade D : " + per);
		}
		else {
			System.out.println("Grade F : " + per);
		}
	}

}
