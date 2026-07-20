package weeklyassignment_01;

public class Program03_SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=4567;
		int sum=0;
		for(;num>0;)
		{
			int lastDigit=num%10;
			sum=sum+lastDigit;
			num=num/10;
		}
			System.out.println("Sum of the Digits:"+sum);
		}

	}
