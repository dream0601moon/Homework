package entity;
import java.util.Scanner;
public class CustInformation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in=new Scanner(System.in);
		String[][]cust =new String[2][3];
		System.out.println("会员信息依次为会员卡号、会员姓名、会员积分");
		for (int i =0; i < 2; i++) {
			System.out.println("输入第"+(i+1)+"个会员的信息");
		for (int j = 0; j < 3; j++) {
			cust[i][j]=in.next();
		}
		}
		System.out.println("*******************会员信息*****************\t");
		System.out.println("会员卡号\t\t会员姓名\t\t会员积分\t");
		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(cust[i][j]+"\t");
				System.out.print('\t');
			}
			System.out.print('\n');
		}
		in.close();
	}

}
