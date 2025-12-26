package Day_4;

class Temperature
{
	private final double celsius;
	
	public Temperature(double celsius)
	{
		this.celsius = celsius;
	}
	public double toFahrenheit()
	{
		return (celsius * 9/5) + 32;
	}
	public Temperature withCelsius(double c)
	{
		return new Temperature(c);
	}
}
public class Temp {

	public static void main(String[] args) {
		Temperature t = new Temperature(25.0);
		System.out.println(t.toFahrenheit());
		Temperature t2 = t.withCelsius(30.0);

	}

}
