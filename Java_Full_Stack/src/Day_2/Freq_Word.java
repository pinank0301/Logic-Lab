package Day_2;

public class Freq_Word {

	public static void main(String[] args) {
		String str = "Java is fun and Java is powerful";
		String words[] = str.split(" ");
		
		for(int i=0; i<words.length; i++)
		{
			int count = 0;
			boolean firstTime = true;
			
			for(int j = 0; j < i; j++)
			{
				if(words[i].equals(words[j]))
						{
							firstTime = false;
						}
			}
			if(!firstTime)
				continue;
			
			for(int k = 0; k < words.length; k++)
			{
				if(words[i].equals(words[k]))
				{
					count++;
				}
			}
			System.out.println(words[i] + " : " + count);
		}
	}

}
