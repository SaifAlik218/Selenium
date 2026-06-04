package inheritance;

public class MultiLevelInheritancePersonMain_1 {

	public static void main(String[] args) {
		MultiLevelInheritanceManager_1 m1 = new MultiLevelInheritanceManager_1();
		m1.displayPersonDetails();
		System.out.println(m1.getName());
		m1.displayEmployeeDetails();
		System.out.println(m1.getEmpId());
		m1.displayManagerDetails();
		System.out.println(m1.getDepartment());
	}

}
