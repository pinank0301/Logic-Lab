package Day_4;
class Math
{
	public static int max(int a, int b) {
		if(a > b) {
			return a;
		}
		else {
			return b;
		}
	}
	public static int clamp(int v, int min, int max)
	{
		if(v < min)
		{
			return min;
		}
		else if(v > max)
		{
			return max;
		}
		else
		{
			return v;
		}
	}
}
public class Math_Util {

	public static void main(String[] args) {
		System.out.println(Math.max(7, 3));
		System.out.println(Math.clamp(15, 0, 10));
		System.out.println(Math.clamp(-3, -2, 5));
	}

}
