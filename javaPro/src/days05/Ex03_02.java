package days05;

public class Ex03_02 {

	public static void main(String[] args) {

		//1~10까지의 홀수의 합

		int	sum = 0;
		int i = 0;

		while (i < 10) {
			i++;
			if (i%2==0) continue;
			System.out.printf("+%d",i);
			sum += i; 
			

		}
		System.out.printf("=%d", sum);


	}

}
