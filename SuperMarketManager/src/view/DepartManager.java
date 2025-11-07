package view;

import java.util.Scanner;

public class DepartManager  extends Employee{
	public double departsum;
	Scanner in=new Scanner(System.in);
	public double monthsalary(){ 
		System.out.println("请输入部门经理本月的部门销售总额：");
		departsum=in.nextDouble();
		monthsalary=basesalary+1000+departsum*0.005;
		return monthsalary;
	}

public static void main(String[]args) {
	DepartManager department=new DepartManager();
	department.departsum=20000;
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
	System.out.println("***************************************会员信息*********************************************");
	System.out.println("员工编号\t员工姓名\t员工性别\t员工年龄\t所属部门\t员工电话\t\t员工地址\t\t员工类别\t基本工资\t月工资");
	System.out.println(department.workno+"\t"+department.name+"\t"+department.sex+"\t"+department.age+"\t"+department.department+"\t"+department.phone+"\t"+department.address+"\t"+department.type+"\t"+department.basesalary+"\t"+department.monthsalary);
	department.talk();
}
}

