package abstraction;

public class Driver {
	public static void main(String[] args) {
		Parent p = new Child();
		p.m1();
		Child c=(Child) p;
		c.m1();
	}

}
