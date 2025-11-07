package data;

import java.util.Scanner;

public class CustTest {
public String custNo;//声明会员类的属性会员卡号
public String custName;//声明会员类的属性会员姓名
public String custBir;//声明会员类的属性会员年龄
public String custScore;//声明会员类的属性会员积分
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CustTest cust=new CustTest();//创建会员类对象Cust
		Scanner in=new Scanner(System.in);//创建输入类对象in
		System.out.println("***************************************会员信息测试***************************************");
		System.out.println("请输会员的卡号：");
		cust.custNo=in.next();		//
		System.out.println("请输入会员姓名:");
		cust.custName=in.next();	//
		System.out.println("请输入会员年龄：");
		cust.custBir=in.next();
		System.out.println("请输入会员积分：");
		cust.custScore=in.next();
		System.out.println("**********************************会员信息**********************************************");
		System.out.println("\t会员卡号\t\t会员姓名\t\t会员年龄\t\t会员积分");
		System.out.println("\t"+cust.custNo+"\t\t"+cust.custName+"\t\t"+cust.custBir+"\t\t"+cust.custScore);
		in.close();
	}

}
