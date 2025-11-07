package view;
import java.util.Scanner;//导入输入类包
public class SuperMain {     //创建SuperMain类
	public static void main(String[] args) { //main（）方法
		//利用输出方法输出界面所需要的字符内容
		Scanner in=new Scanner(System.in);
		/*创建Scanner类的实验对象in*/
		String answer="yes";
		while(answer.equals("yes")) {
	System.out.println("\t\t欢迎使用淘淘乐购管理系统");
	System.out.println("************************************************************");
	System.out.println("\t\t    1.会员信息管理");
	System.out.println("\t\t    2.购物结算");
	System.out.println("\t\t    3.真情回馈");
	System.out.println("\t\t    4.注销");
System.out.println("*********************************************************");
	System.out.println("请选择数字（1-4）：");
	int i=in.nextInt();
	/*从键盘接收整型数据并赋给整型变量i*/
	switch(i) {
	case 1:
		System.out.print("1.会员信息管理");
		break;
	case 2:
		System.out.println("2.购物结算");
		break;
	case 3:
		System.out.println("3.真情回馈");
		break;
	case 4:
		System.out.println("4.注销");
		break;
	default:
		System.out.println("输入错误，请输入1-4之间的数字！");
		break;
		
	}
	System.out.println("您需要重新选择吗？yes或者no");
	answer=in.next();
}
	System.out.println("本次操作已经退出，请重新运行系统！");
	in.close();
	}

}
