package view;
import  java.util.Scanner;//导入输入类包
public class Pay {
	public static void main(String[] args) {
	//为衬衫的价格、衬衫的数量、运动鞋的价格、运动鞋数量的定义变量
		int shirtPrice,shirtNo,shoePrice,shoeNo;
		//定义折扣率常量
		 final double DI =0.8;
	Scanner in=new Scanner(System.in);/*创建Scanner类实例对象in*/
	System.out.println("请输入衬衫价格：");//输出提示性语句
			shirtPrice=in.nextInt();//从键盘接收整型数据并赋给变量shirtPrice*/
	System.out.println("请输入衬衣的数量：");/*输出提示性语句*/
			shirtNo=in.nextInt();/*从键盘接收整型数据并赋给变量shirtNo*/
	System.out.println("请输入运动鞋的价格：");/*输出提示性语句*/
			shoePrice=in.nextInt();/*从键盘接收整型数据并赋给变量shoePrice*/
	System.out.println("请输入运动鞋数量：");/*输出提示性语句*/
			shoeNo=in.nextInt();/*从键盘接收整型数据并赋给变量shhoeNo*/
	System.out.println("\n*******消费单*******\n");
	System.out.println("购买物品\t"+"单价\t"+"\t数量\t");
	System.out.println("衬衣\t"+"￥"+shirtPrice+"\t\t"+shirtNo+"\t\t");
	System.out.println("运动鞋\t"+"￥"+shoePrice+"\t\t"+shoeNo+"\t\t");
	System.out.println("折扣：\t"+DI);
	System.out.println("\n*******************\n");
in.close();
	}

}
