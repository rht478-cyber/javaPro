package days05;

public class Ex02 {

	public static void main(String[] args) {

		//1~10까지의 홀수의 합

		int odd = 0;

		for (int i = 1; i <= 10; i+=2) {
			if (i % 2 == 1) {
				System.out.printf("%d+", i);
				odd += i;
			}	


		}
		System.out.printf("=%d", odd);

	}

}
