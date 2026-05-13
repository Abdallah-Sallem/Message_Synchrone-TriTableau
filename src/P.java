import java.util.concurrent.SynchronousQueue;

public class P extends Thread {
	SynchronousQueue<Integer> c1;
	int Tp[];

	P(int Tp[], SynchronousQueue<Integer> c1) {
		this.c1 = c1;
		this.Tp = Tp;
	}

	public void run() {
		int trouve = 0;
		int i = 0;
		while (trouve == 0) {
			try {
				c1.put(Tp[i]);
				trouve = c1.take();
				i++;
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} 
		System.out.println("min element " + Tp[i - 1]);

	}
}
