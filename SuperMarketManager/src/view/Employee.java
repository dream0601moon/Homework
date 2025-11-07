package view;

public class Employee {
	public String workno;
	public String name; 
	public String sex;
	public int age;
	public String department;
	public String phone;
	public String address;
	public String type;
	public double basesalary;
	public double monthsalary;
	public void talk() {
		System.out.println("员工必须说普通话！");
	}

	public double.monthsalary(){
		monthsalary=basesalary+600;
		return monthsalary;
	}
	public Employee() {
		
	}
	public Employee(String workno,String name,String sex,int age,String department,String phone,String address,
					String type,double basesalary) {
		super();
		this.workno=workno;
		this.name=name;
		this.sex=sex;
		this.age=age;
		this.department=department;
		this.phone=phone;
		this.address=address;
		this.type=type;
		this.basesalary=basesalary;
		this.monthsalary=monthsalary;
	}
	public void show() {
		System.out.println(workno+"\t"+name+"\t"+sex+"\t\t"+age+"\t\t"+department+"\t"+phone+"\t"+address+"\t"+type+"\t"+"\t"+basesalary+"\t"+monthsalary);
		
	}
	
}