package view;
import java.util.Scanner;//导入输入类包
public class CustInformationManager {/*创建CustInformationManager类*/
	public static void main(String[] args) {  //main()方法
		//利用输出方法输出界面所需要的字符内容
		Scanner in=new Scanner(System.in);
		/*创建Scanner类的实验对象in*/
		String answer="yes";
		while(answer.equals("yes")) {
	System.out.print("\n\n\t 淘淘乐购管理系统> 会员信息管理 \n");
	System.out.println("\t**********************************************************");
	System.out.println("\t\t 1.添加会员信息");
	System.out.println("\t\t 2.修改会员信息");
	System.out.println("\t\t 3.查询会员信息");
	System.out.println("\t\t 4.显示会员信息");
	System.out.println("\t\t 5.删除会员信息");
	System.out.println("\t**********************************************************");
	System.out.println("请选择数字（1-5）：");
	int i=in.nextInt();
	/*从键盘接收整型数据并赋给整型变量i*/
	switch(i) {
	case 1:
		System.out.print("1.添加会员信息");
		break;
	case 2:
		System.out.println("2.修改会员信息");
		break;
	case 3:
		System.out.println("3.查询会员信息");
		break;
	case 4:
		System.out.println("4.显示会员信息");
		break;
	case 5:
		System.out.println("5.删除会员信息");
		break;
	default:
		System.out.println("输入错误，请输入1-5之间的数字！");
		break;
	}
	System.out.println("您需要重新选择吗？yes或者no");
	answer=in.next();
}
	System.out.println("本次操作已经退出，请重新运行系统！");
in.close();
}
}
