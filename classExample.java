class student {
	int id;
	String name;
	void setData(int i, String n) {
		id = i;
		name = n;
	}
	void display() {
		System.out.println("ID: "+id);
		System.out.println("Name: "+name);
	}
}
public class classExample{
	public static void main(String [] args) {
		student s1 = new student();
		s1.setData(101,"Bhargavi");
		s1.display();                                                                                                                                                                                                                     
	}
}
