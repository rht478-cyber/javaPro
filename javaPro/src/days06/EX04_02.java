package days06;

public class EX04_02 {

	public static void main(String[] args) {

		int x = 10, y = 20, z = 30;
		if (x>y) {
			System.out.println(x);
			//x z
			if (x>z) {
				System.out.println(x);
			} else {
				System.out.println(z);

			}
		} else {
			if (y>z) {
				System.out.println(y);
			} else {
				System.out.println(z);
			}
			

		}  

		


	}  

}


