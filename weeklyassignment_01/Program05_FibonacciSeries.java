package weeklyassignment_01;

public class Program05_FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=0;
		int b=1;
		int c=0;
	
		System.out.print(a+" "+b+" ");
		
		for(int count=10;count>2;count--)
		{
		c=a+b;
		System.out.print(c+" ");
		a=b;
		b=c;
		
		
	}

}
}
