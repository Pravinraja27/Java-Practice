package inheritance;

class Parent{
	int money=2000;
	void parentMoney() {
		System.out.println("Daddy has "+money);
	}
}

class Child extends Parent {
	void childMoney() {
		System.out.println("Child is using the money of parent :"+money);
	}
}

public class Single_inheritance1 {

	public static void main(String[] args) {
		Child c1=new Child();
		c1.parentMoney();
		c1.childMoney();
	}

}
