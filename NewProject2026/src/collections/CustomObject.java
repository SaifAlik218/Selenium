package collections;

public class CustomObject {
	int id;
	String name;

	CustomObject(int id, String name) {
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Name: " + name + " id: " + id;
	}
	@Override
	public boolean equals(Object o) {
		CustomObject student = (CustomObject) o;
		return this.id == student.id && this.name.equals(student.name);
	}

}
