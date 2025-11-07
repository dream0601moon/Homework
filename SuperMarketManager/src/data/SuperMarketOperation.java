package data;

import java.util.Scanner;



public class SuperMarketOperation {
	Scanner in=new Scanner(System.in);
	Cust cust[]=new Cust[3];
	
	public void init() {
for (int j=0;j<3;j++)
	cust[j]=new Cust();
		
}
	public void add() {
		String answer="yes";
		int i=0;
		int index=-1;
		while(answer.equals("yes")) 
		{	
		for (int k = 0; k < 3; k++) 
			if (cust[k].custNo == null) {
				index=k;
				break;
			}
		else 
			
				index=-1;
			if (index!=-1) {
				System.out.println("请输入第"+(index+1)+"个会员的会员卡号：");
				cust[index].custNo=in.next();
				System.out.println("请输入第"+(index+1)+"个会员的会员姓名：");
				cust[index].custName=in.next();
				System.out.println("请输入第"+(index+1)+"个会员的会员生日：");
				cust[index].custBir=in.next();
				System.out.println("请输入第"+(index+1)+"个会员的会员积分：");
				cust[index].custScore=in.nextInt();
			}	else {
				System.out.println("对不起，会员已满!");
			}
			System.out.println("你还要继续输入吗？yes或no");
			answer=in.next();
		}
		if (answer.equals("no")) {
			custinformationmanagershow();
		
		}
		}
		
		
public void dele() {
	String answer="yes";
	while(answer.equals("yes")) {
System.out.println("请输入你想要删除的会员的卡号：");
String no=in.next();
for (int i = 0; i < cust.length; i++) {
	if (cust[i].custNo.equals(no)) {
		cust[i]=new Cust();
		break;
	}
}
System.out.println("你想继续删除吗？yes或no");
answer=in.next();
	}
	if (answer.equals("no")) {
		custinformationmanagershow();
	}
}

public void modify() {
	System.out.println("请输入您想要修改的卡号：");
	String no=in.next();
	int index=-1;
	String answer="yes";
	while(answer.equals("yes")) {
		for (int i = 0; i < cust.length; i++) {
			if (cust[i].custNo.equals(no)) {
				index=i;
				break;
	}
		}
		if (index!=-1) 
		{
			
System.out.println("请输入修改后的会员姓名：");
String name=in.next();
cust[index].custName=name;
System.out.println("请输入修改后的会员生日：");
String Bir=in.next();
cust[index].custBir=Bir;
System.out.println("请输入修改后的会员积分");
int score=in.nextInt();
cust[index].custScore=score;
		}
System.out.println("你还要继续修改吗？yes或no");
	answer=in.next();
	}
	if (answer.equals("no")) {
		custinformationmanagershow();
	}
	}
public void search() {
    System.out.println("请输入你想查询的会员卡号：");
    String no=in.next();
    int index=-1;
    String answer="yes";
    while(answer.equals("yes")) {
        for(int i=0;i<cust.length;i++) {
            if(cust[i].custNo.equals(no))
                {index=i;
                break;}
        }
        if(index!=-1) {
            System.out.println("你查询的会员信息为：");
            System.out.println("会员卡号\t会员姓名\t会员生日\t会员积分");
            System.out.println(
                cust[index].custNo + "\t" + cust[index].custName + "\t" + cust[index].custBir + "\t" + cust[index].custScore);
        }
        System.out.println("你还想继续查询吗？yes 或 no");
        answer=in.next();
    }
}
public void custshow() {
    System.out.println("你输入的会员信息为：");
    System.out.println("会员卡号\t会员姓名\t会员生日\t会员积分");
    for (int i = 0; i < 3; i++) {
        if (cust[i].custNo != null)
        	System.out.println(  cust[i].custNo + "\t" + cust[i].custName + "\t" + cust[i].custBir + "\t" + cust[i].custScore);
    }
    System.out.println("你还想继续操作吗？yes 或 no");
    String answer=in.next();
    if(answer.equals("yes")) {
        custinformationmanagershow();
    }
    else
    {
        supermainshow();
    }
    }
public void loginshow() {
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
		supermainshow();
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

public void supermainshow() {
	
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
	custinformationmanagershow();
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
}

public void custinformationmanagershow() {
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
	add();
	break;
case 2:
	modify();
	break;
case 3:
	search();
	break;
case 4:
	custshow();
	break;
case 5:
	dele();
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


public static void main(String[]args) {
	SuperMarketOperation s=new SuperMarketOperation();
	s.init();
	s.loginshow();
}
	
}
