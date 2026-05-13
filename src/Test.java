import java.util.concurrent.SynchronousQueue;;
public class Test
{
	public static void main(String  args[])
	{
		int[] Tp= {3,6,8};
		int[] Tq= {0,8,9};
		int[] Tr= {2,8,10};
		int n=3;
		SynchronousQueue <Integer> c1=new SynchronousQueue<Integer>();
		SynchronousQueue <Integer> c2=new SynchronousQueue<Integer>();
		P p=new P(Tp,c1);
		Q q=new Q(Tq,n, c1,c2);
		R r=new R(Tr,n,c2);
		p.start();
		q.start();
		r.start();
	}}
