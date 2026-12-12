package Sort_Search;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Bai02 {
	public static void main(String[] args) {
		/*
		 * Bài 2. Sắp xếp theo trị tuyệt đối
		 * Cho mảng số nguyên A[] có N phần tử, hãy sắp xếp các phần tử trong mảng theo thứ tự giá trị tuyệt đối tăng dần. 
		 * Nếu có 2 số có cùng giá trị tuyệt đối thì số nào xuất hiện trước sẽ được in ra trước.
		 */
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> a = new ArrayList<>();
		int n = sc.nextInt();
		for(int i = 0; i < n; i++)
		{
			a.add(sc.nextInt());
		}
		//Cách 1
		Collections.sort(a, new Comparator<Integer>() {
			@Override
			public int compare(Integer x, Integer y)
			{
				return Math.abs(x) - Math.abs(y);
			}
		});
		
		//Cách 2
		Collections.sort(a, (x, y) -> Integer.compare(Math.abs(x), Math.abs(y)));
		for(int x : a) System.out.print(x + " ");
	}
}
