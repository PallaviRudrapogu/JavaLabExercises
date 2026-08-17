class overload{
	void add(int a,int b) {
		System.out.println("sum(int):"+(a+b));
	}
	void add(double a, double b) {
		System.out.println("sum(double):"+(a+b));
	}
	void add(int a,int b,int c) {
		System.out.println("sum(3ints):"+(a+b+c));
	}
}
public class MethodOverloading {
	public static void main(String [] args) {
		overload obj = new overload();
		obj.add(10,20);
		obj.add(5.5,2.5);
		obj.add(1, 2,3);
	}
}
