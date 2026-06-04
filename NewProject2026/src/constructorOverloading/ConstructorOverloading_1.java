package constructorOverloading;

public class ConstructorOverloading_1 {

	String name;
	long phoneNo;
	String address;

	ConstructorOverloading_1() {
		name = "unknown";
		phoneNo = 0;
		address = "unknown";
	}

	ConstructorOverloading_1(String name) {
		this.name = name;/*this key is used to point the current object otherwise complier will gets confused
							and it will fetch the value of local variable */
	}

	ConstructorOverloading_1(String name, long phoneNo) {
		this.name = name;
		this.phoneNo = phoneNo;
	}

	ConstructorOverloading_1(String name, long phoneNo, String address) {
		this.name = name;
		this.phoneNo = phoneNo;
		this.address = address;
	}

	public static void main(String[] args) {
		ConstructorOverloading_1 c1 = new ConstructorOverloading_1();
		System.out.println("name " + c1.name + " phoneNo " + c1.phoneNo + " address " + c1.address);
		ConstructorOverloading_1 c2 = new ConstructorOverloading_1("Saif");
		System.out.println("name " + c2.name + " phoneNo " + c2.phoneNo + " address " + c2.address);
		ConstructorOverloading_1 c3 = new ConstructorOverloading_1("Meghana", 9147100694l);
		System.out.println("name " + c3.name + " phoneNo " + c3.phoneNo + " address " + c3.address);
		ConstructorOverloading_1 c4 = new ConstructorOverloading_1("XYZ", 9147100694l, "Bangalore");
		System.out.println("name " + c4.name + " phoneNo " + c4.phoneNo + " address " + c4.address);

	}

}
