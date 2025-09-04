package JavaInterviewQuestion;

public class SwapOfNumber {

	public static void main(String[] args) {

		int a=10;
		int b=20;
	/*	int c;
		
		// 1st logic
		c=a;
		a=b;
		b=c;
		
		System.out.println("After swaping"+a +":"+b);
	*/	
		// 2nd logic without using 3rd variable
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("After swaping"+a +":"+b);
		
	}

}
