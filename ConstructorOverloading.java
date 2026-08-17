class Student1{
	int id;
	String name;
	Student1(){
		id = 0;
		name = "Unknown";
	}
	Student1(int i, String n){
		id = i;
		name = n;
	}
	void display() {
		System.out.println("ID: "+id+"Name: "+name);
	}
}
public class ConstructorOverloading {
	public static void main(String[] args) {
		Student1 s1 = new Student1();
		Student1 s2 = new Student1(102,"Bhargavi");
		s1.display();
		s2.display();
	}
}
