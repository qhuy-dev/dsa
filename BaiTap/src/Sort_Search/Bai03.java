import java.util.ArrayList;
import java.util.Scanner;

public class Bai03 {
	public static int SumDigit(int n)
	{
		int sum = 0;
		while(n != 0)
		{
			int digit = n % 10;
			sum += digit;
			n /= 10;
		}
		return sum;
	}
	
	public static void main(String[] args) {
		/*
		 * Bài 3. Sắp xếp theo tổng chữ số
		 * Cho mảng số nguyên A[] có N phần tử, 
		 * hãy sắp xếp các phần tử trong mảng theo thứ tự tổng chữ số tăng dần,
		 * nếu 2 số có cùng tổng chữ số, thì số nào nhỏ hơn sẽ được in trước.   
		 */
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> a = new ArrayList<>();
		int n = sc.nextInt();
		for(int i = 0; i < n; i++)
		{
			a.add(sc.nextInt());
		}
		System.out.println(SumDigit(n));
	}
}
