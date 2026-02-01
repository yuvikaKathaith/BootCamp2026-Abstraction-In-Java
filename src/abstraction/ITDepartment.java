package abstraction;
 
public abstract class ITDepartment implements Employee {
 
	public abstract void dept();
	public abstract void salary();
	
	public void SetUp() {
		System.out.println("SetUp: Dell Desktop setup");
	}
	public void support() {
		System.out.println("Support: IT Service Desk");
	}
	
}
 