package view;
import java.util.Calendar;
import  java.util.Scanner;

import data.Cust;
public class CustPay {
public void pay() {		
		//第一步：添加断点（错误行、第一行）
		//第二步:debug模式运行
		//第三步：快捷键
		//f6每次执行一行
		//f5进入方法内部跟踪
		//f8执行到下一个断点
		//为衬衫的价格、衬衫的数量、运动鞋的价格、运动鞋数量的定义变量
int shirtPrice,shirtNo,shoePrice,shoeNo;
				//定义折扣率常量
		double finalPay;double returnMoney;int score;
		final double DI =0.8;
		Scanner in=new Scanner(System.in);
		System.out.println("请输入衬衫价格：");//输出提示性语句
		shirtPrice=in.nextInt();//从键盘接收整型数据并赋给变量shirtPrice*/
System.out.println("请输入衬衣的数量：");/*输出提示性语句*/
		shirtNo=in.nextInt();/*从键盘接收整型数据并赋给变量shirtNo*/
System.out.println("请输入运动鞋的价格：");/*输出提示性语句*/
		shoePrice=in.nextInt();/*从键盘接收整型数据并赋给变量shoePrice*/
System.out.println("请输入运动鞋数量：");/*输出提示性语句*/
		shoeNo=in.nextInt();/*从键盘接收整型数据并赋给变量shhoeNo*/
		
	 finalPay=(shirtPrice*shirtNo+shoePrice*shoeNo)*DI;
				//计算消费总金额
		returnMoney=1200-finalPay; //计算找零
	 score=(int)finalPay/100*3;//计算本次购物所获积分
//（这行书上写多了，会多出一行金额总计，与下方重复）System.out.println("金额总计:\t"+"\t￥"+(double)Math.round(finalPay*100)/100);
	//利用Math.round()函数将double类型数据保留两位小数输出消费总额
//（这行书上写多了，会多出一行找钱，与下方重复）System.out.println("找钱：\t"+"\t￥"+(double)Math.round(returnMoney*100)/100);
	//利用Math.round()函数将double类型数据保留两位小数输出找零
System.out.println("\n*****************消费单****************\n");
System.out.println("购买物品\t"+"单价\t"+"\t数量\t"+"\t金额\t");
System.out.println("衬衣\t"+"￥"+shirtPrice+"\t\t"+shirtNo+"\t\t"+"￥"+(shirtPrice*shirtNo)+"\t\t");
System.out.println("运动鞋\t"+"￥"+shoePrice+"\t\t"+shoeNo+"\t\t"+"￥"+(shoePrice*shoeNo)+"\t\t");
System.out.println("折扣：\t\t\t8折");
System.out.println("金额总计：\t"+"\t￥"+(double)Math.round(finalPay*100)/100);
System.out.println("实际付费：\t\t￥1200");
System.out.println("找钱：\t"+"\t￥"+(double)Math.round(returnMoney*100)/100);
System.out.println("本次购物所获得的积分是："+score);
System.out.println("\n******************************************\n");
in.close();
	}
public void display(Calendar cal) {
	String[] am_pm= {"上午","下午"};
	System.out.print(cal.get(Calendar.YEAR)+".");
	System.out.print((cal.get(Calendar.MONTH)+1)+".");
	System.out.print(cal.get(Calendar.DATE)+"");
	System.out.print(am_pm[cal.get(Calendar.AM_PM)]+"");
	System.out.print(cal.get(Calendar.HOUR)+":");
	System.out.print(cal.get(Calendar.MINUTE)+":");
	System.out.println(cal.get(Calendar.SECOND));
}
	

public static void main(String[] args) {
	// TODO Auto-generated method stub
	//逻辑问题：调试代码 
	Scanner in=new Scanner(System.in);
	Cust cust=new Cust();
	System.out.println("请输入需要结算的会员卡号：");
	cust.custNo=in.next();
	StringBuffer str=new StringBuffer(cust.custNo);
	System.out.println(str.append("会员你好，感谢你来到淘淘乐购购物中心！"));
	CustPay custPay=new CustPay();
	custPay.pay();
	Calendar calendar=Calendar.getInstance();
	CustPay testCalendar=new CustPay();
	System.out.print("当前的日期时间：");
	testCalendar.display(calendar);
	in.close();
}
}
//我通过自学掌握了调试，我真棒哈哈哈