package view;

import view.DepartManager.Saler;

public class EmployeeTest {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
System.out.println("***********************************************员工信息**********************************************");
DepartManager department=new DepartManager();
	department.workno="10001";
	department.name="张丽丽";
	department.sex="女";
	department.age=28;
	department.type="部门经理";
	department.phone="12345671234";
	department.address="山东省聊城市";
	department.department="衣服1组";
	department.basesalary=1800;
	department.monthsalary=department.monthsalary();
	Employee employee=new Employee("10003","王花花","女",36,"后勤部",
										"15463456662","山东省济南市","一般员工",1800);
	employee.monthsalary=employee.monthsalary();
	Saler saler=new Saler();
	saler.workno="10002";
	saler.name="李小强";
	saler.sex="男";
	saler.age=38;
	saler.type="销售人员";
	saler.phone="13645346712";
	saler.address="山东省聊城市";
	saler.department="衣服2组";
	saler.basesalary=1800;
	saler.monthsalary=saler.monthsalary();
	System.out.println("员工编号\t员工姓名\t员工性别\t员工年龄\t所属部门\t员工电话\t员工地址\t\t员工类别\t基本工资\t月工资");
	department.show();
	employee.show();
	saler.show();
	}

}
