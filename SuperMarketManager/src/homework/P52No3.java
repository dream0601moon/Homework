package homework;
import java.util.Scanner;//导入输入类包
public class P52No3 {

	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		int n1,n2;
		Scanner in=new Scanner(System.in);/*创建Scanner类实例对象in*/
		System.out.println("请输入n1的值：");
		n1=in.nextInt();
		System.out.println("请输入n2的值：");
		n2=in.nextInt();
		System.out.println("n1+n2="+(n1+n2));
		System.out.println("n1-n2="+(n1-n2));
		System.out.println("n1*n2="+(n1*n2));
		System.out.println("n1/n2="+(n1/n2));
		System.out.println("n1%n2="+(n1%n2));
		in.close();
	}

}
