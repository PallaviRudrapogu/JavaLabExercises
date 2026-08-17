class animal{
	void eat() {
		System.out.println("Animal is eating");
	}
}
class Dog extends animal{
	void bark() {
		System.out.println("Dog is barking");
	}
}
class puppy extends Dog{
	void weep() {
		System.out.println("puppy is weeping");
	}
}
public class MultiLevelinheritance {
	public static void main(String [] args) {
		puppy p = new puppy();
		p.eat();
		p.bark();
		p.weep();
	}

}
