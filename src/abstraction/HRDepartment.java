package abstraction;
 
public class HRDepartment extends ITDepartment {
 
	public void dept() {
		System.out.println("Dept: Engineering");
	}
	public void salary() {
		System.out.println("Salary: This is the salary block");
	}
	public void bonus() {
		System.out.println("Bonus: This is the bonus block");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HRDepartment obj = new HRDepartment();
		obj.dept();
		obj.salary();
		obj.SetUp();
		obj.support();
		obj.bonus();
		System.out.println("=================================");
		ITDepartment obj1 = new HRDepartment();
		obj1.dept();
		obj1.salary();
		obj1.SetUp();
		obj1.support();
	}
 
}