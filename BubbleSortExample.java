import java.util.Scanner;
public class BubbleSortExample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n;
		System.out.println("Enter number of elements:");
		n = sc.nextInt();
		
		int arr[] = new int[n];
		System.out.println("Enter Elements:");
		for (int i = 0; i<n-1; i++)
			arr[i] = sc.nextInt();
		for (int i = 0; i<n; i++) {
			for(int j = 0; j<n-1; j++) {
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					
				}
			}
		}
		System.out.println("Sorted elements:");
		for (int i = 0; i<n; i++)
			System.out.print(arr[i] + " ");
		sc.close();
	}
}
