package Sort_Search;
import java.util.ArrayList;
import java.util.Scanner;

public class Bai04 {
	public static void main(String[] args) {
		/*
		 * Bài 1. Các số khác nhau trong mảng
		 * Cho mảng số nguyên gồm N phần tử. 
		 * Hãy đếm xem mảng có bao nhiêu phần tử riêng biệt.
		 */
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> a = new ArrayList<>();
		int n = sc.nextInt();
		for(int i = 0; i < n; i++)
		{
			a.add(sc.nextInt());
		}
		
	}
}
