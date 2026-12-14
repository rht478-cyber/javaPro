package days05;

public class Ex02_02 {

	public static void main(String[] args) {

		//1~10까지의 홀수의 합

		int	sum = 0;
		int i = 1;

		while (i <= 10) {

			System.out.printf("+%d",i);
			sum += i; 
			i+=2;

		}
		System.out.printf("=%d", sum);


	}

}
