package JavaInterviewQuestion;

public class equals_equalsmethod {

	public static void main(String[] args) {
		String s="hello";
		String s1="hello";
		String s3= new String("hello");
		
		System.out.println("s==s1"+ (s == s1));
		System.out.println("s==s3"+ (s == s3 ));
		System.out.println("s.equals(s3)"+s.equals(s3));
		System.out.println("s1.equals(s3)"+s1.equals(s3));
		
	}

}
