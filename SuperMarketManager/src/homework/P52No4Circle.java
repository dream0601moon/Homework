package homework;
import java.util.Scanner;//导入输入类包
public class P52No4Circle {
	double Radius;
	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		Scanner in=new Scanner(System.in);/*创建Scanner类实例对象in*/
		System.out.println("请输入半径的值：");
		 double Radius=in.nextDouble();
		System.out.println("周长"+"="+(2*Math.PI*Radius));
		System.out.println("面积"+"="+(Math.PI*Radius*Radius));
		
		in.close();
	}

}
