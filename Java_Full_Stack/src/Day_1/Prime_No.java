//Find if given Integer is a prime Number or not
//Task: Given an integer element print if given integer is an prime number or not
//Example Input: 17
//Expected Output: 17 is an Prime number

package Day_1;


public class Prime_No {

public static void main(String[] args) {
	int n = 13;
	boolean isPrime = true;
	
	if(n <= 1) {
		System.out.println("Not a valid number to check Prime or Non Prime");
	}
	for(int i=2; i < n; i++) {
		if(n % i == 0 ) {
			isPrime = false;
			
		}
	}
	
	if(isPrime)
		System.out.println(n +" is a Prime number");
	else
		System.out.println(n + " It is not a prime number");
}

}