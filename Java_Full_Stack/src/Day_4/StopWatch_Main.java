package Day_4;

class StopWatch
{
	private boolean running;
	private int ticks;
	
	public void start()
	{
		running = true;
	}
	public void stop()
	{
		running = false;
	}
	public void reset()
	{
		ticks = 0;
	}
	public int elapsed()
	{
		return ticks;
	}
	public void tick() {
		if(running) {
			ticks ++;
		}
	}
}


public class StopWatch_Main {

	public static void main(String[] args) {
		
		StopWatch sw = new StopWatch();
		sw.start();
		for(int i=0; i<1000; i++) {
			sw.tick();
		}
		sw.stop();
		
		System.out.println(sw.elapsed());
		sw.reset();
		System.out.println(sw.elapsed());
	}

}
