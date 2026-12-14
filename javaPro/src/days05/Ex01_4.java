package days05;

public class Ex01_4 {

	public static void main(String[] args) {

		int sum = 0;
		int i = 1;

		while (i <= 10) {
			System.out.printf("%d+", i);
			sum += i; 
			i++;
		}
		
		System.out.printf("=%d\n", sum);
		
		sum = 0;
		i = 10;
		
		while (i >= 1) {
			System.out.printf("%d+", i);
			
		    sum += i;
		    i--;
						
		}
		
		System.out.printf("=%d", sum);
	} 

} 


