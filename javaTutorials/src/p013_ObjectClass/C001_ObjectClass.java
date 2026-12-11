package p013_ObjectClass;

public class C001_ObjectClass {

//	Object Class - It is the parent class of all Java classes.
//	Common Methods - toString(), equals(), hashCode(), getClass()

//	Q) Difference Between == and equals() ?
//		1) ==       -> compares memory addresses
//		2) equals() -> compares object contents

	public static void main(String[] args) {

		Employee employee1 = new Employee(101, "Virat");
		Employee employee2 = new Employee(101, "Virat");
		Employee employee3 = new Employee(102, "Rohit");

//		------------------------------------------------------------------------------------------------

//		toString()
		System.out.println("toString(): " + employee1);
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		equals()
		System.out.println("employee1.equals(employee2): " + employee1.equals(employee2));
		System.out.println("employee1.equals(employee3): " + employee1.equals(employee3));
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		hashCode()
		System.out.println("employee1 HashCode: " + employee1.hashCode());
		System.out.println("employee2 HashCode: " + employee2.hashCode());
		System.out.println("employee3 HashCode: " + employee3.hashCode());
		System.out.println();

//		------------------------------------------------------------------------------------------------

//		getClass()
		System.out.println(employee1.getClass().getName());
	}
}

class Employee {
	int id;
	String name;

	public Employee(int id, String name) {
		this.id = id;
		this.name = name;
	}

//	Override toString()
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + "]";
	}

//	Override equals()
	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}
		if (object == null || getClass() != object.getClass()) {
			return false;
		}
		Employee employee = (Employee) object;
		return id == employee.id && name.equals(employee.name);
	}

//	Override hashCode()
	@Override
	public int hashCode() {
		return id + name.hashCode();
	}
}