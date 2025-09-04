package JavaInterviewQuestion;

public class ResverseOfString {

	public static void main(String[] args) {

		String name="Amit";
		
	String s=	new StringBuilder(name).reverse().toString();
	System.out.println("Original input : "+name);
	System.out.println("reverse output : "+s);
	
	System.out.println("---------------------------------------");
	
	// By loop
	
	String w="java";
	String reversed=" ";
	
	for (int i = w.length()-1; i >=0; i--) {
		
		reversed = reversed + w.charAt(i);
	//	reversed +=w.charAt(i);  upper ke line ko hum ese bhi likh sakte hai
		
	}
	
	System.out.println("Original Input : "+w);
	System.out.println("Reversed Output : "+reversed);
	}

}
