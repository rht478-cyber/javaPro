package days06;

public class EX04_3 {

	public static void main(String[] args) {

		int a = 25, b = 20, c = 30, d = 50, e = 100;

		/*
		int max = a > b ? a : b;
		max = max > c ? max : c;
		max = max > d ? max : d;
		max = max > e ? max : e;
		*/
		
		int max = Math.max(a, b);
		max = Math.max(max, c);
		max = Math.max(max, d);
		max = Math.max(max, e);
		
		
		
		
		System.out.println(max);
	}  

}


