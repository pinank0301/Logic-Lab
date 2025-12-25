//Reverse Words in a Sentence
//
//Topic: Strings
//Task: Given a sentence, reverse each word but keep the word order same.
//Example Input: "Java is fun"
//Expected Output: "avaJ si nuf"
package Day_2;

public class Reverse_Words {

	public static void main(String[] args) {
		String sentence = "Java is fun";
		// converting string into separate words array 
		String words[] = sentence.split(" ");
		String res = "";
		for(String word : words) {
			String rev = "";
			for(int i = word.length() - 1; i >= 0; i--) {
				rev += word.charAt(i);
			}
			res += rev + " ";
		}
		System.out.println(res);

	}

}
