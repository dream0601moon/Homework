package view;

import java.util.Scanner;

public class CustTest {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in=new Scanner(System.in);
		Cust cust=new Cust();
		System.out.println("**************************会员封装********************************");
		System.out.println("请输入会员卡号：");
		cust.setCustNo(in.next());
		System.out.println("请输入会员姓名：");
		cust.setCustName(in.next());
		System.out.println("请输入会员生日：");
		cust.setCustBir(in.next());
		System.out.println("请输入会员积分：");
		cust.setCustScore(in.nextInt());
		System.out.println("你输入的会员信息是：");
		System.out.println("会员卡号"+"\t"+"会员姓名"+"\t"+"会员生日"+"\t"+"会员积分"+"\t");
			System.out.println(cust.getCustno()+"\t"+cust.getCustname()+"\t"+cust.getCustBir()+"\t"+cust.getCustScore());
	in.close();
	}

}

