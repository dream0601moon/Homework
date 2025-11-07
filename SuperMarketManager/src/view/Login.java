package view;
import java.util.Scanner;//导入输入类包

public class Login {			//创建Login类
	
public static void main(String[] args) {//main()方法
	//利用输出方法输出界面所需要的字符内容

	Scanner in=new Scanner(System.in);
	/*创建Scanner类的实验对象in*/
	int i;
	String answer="yes";
	while(answer.equals("yes")) {
	System.out.println("\t\t 欢迎使用淘淘乐购管理系统");
	System.out.println("************************************************************");
	System.out.println("\t\t  1.登录系统");
	System.out.println("\t\t  2.退出");
	System.out.println("************************************************************");
	System.out.println("请选择数字（1-2）：");
	i=in.nextInt();
	/*从键盘接收整型数据并赋给整型变量i*/
	
	switch(i) {
	case 1:
		System.out.print("登录成功");
		break;
	case 2:
		System.out.println("退出系统");
		break;
	default:
		System.out.println("输入错误，请输入1-2之间的数字！");
		break;
	}
	System.out.println("您需要重新选择吗？yes或者no");
	answer=in.next();
}
	System.out.println("本次操作已经退出，请重新运行系统！");
	in.close();
	}
}


