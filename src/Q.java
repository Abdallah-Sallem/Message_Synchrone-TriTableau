import java.util.concurrent.*;

public class Q extends Thread {
	SynchronousQueue<Integer> c1;
	SynchronousQueue<Integer> c2;
	int Tq[];
	int n;

	Q(int Tq[], int n, SynchronousQueue<Integer> c1, SynchronousQueue<Integer> c2) {
		this.n = n;
		this.Tq = Tq;
		this.c1 = c1;
		this.c2 = c2;
	}

	int recherche(int x){
		int i = 0;
		while (i < n) {
			if (Tq[i] == x)
				return 1;
			i++;
		}
		return 0;
	}

	public void run() {
		int trouve =0;
		int x ;
		int b;
		while (trouve == 0) {
			try {
				x = c1.take();
				b = recherche(x);
				if (b == 1) {
					c2.put(x);
					trouve = c2.take(); 
					c1.put(trouve);
				} else {
					c1.put(0);
				}

			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
	}
}
