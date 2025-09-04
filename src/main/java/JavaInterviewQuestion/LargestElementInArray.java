package JavaInterviewQuestion;

public class LargestElementInArray {

	public static void main(String[] args) {

		int arr[] = { 2, 4, 5, 1, 7 };

		int max = arr[0];

		for (int i : arr) {

			if (i > max)
				max = i;

		}
		System.out.println(max);
	}

}
