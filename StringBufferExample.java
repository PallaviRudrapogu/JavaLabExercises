import java.util.Scanner;
public class StringBufferExample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter  string: ");
		String str = sc.nextLine();
		
		StringBuffer sb = new StringBuffer(str);
		System.out.println("Enter index to delete character: ")
		;
		int index = sc.nextInt();
		
		if (index > 0 && index < sb.length()) {
			sb.deleteCharAt(index);
			System.out.println("After deleting characterss: "+sb);
		} else {
			System.out.println("Invalid index");
		}
		
		System.out.println("Enter start and end index to delete: ");
		int start = sc.nextInt();
		int end = sc.nextInt();
		
		if (start >= 0 && end <= sb.length() && start < end) {
			sb.delete(start, end);
			System.out.println("After deleting substrnig: "+ sb);
		}
		else {
			System.out.println("Invalid range");
			
		}
		sc.close();
	}
}

