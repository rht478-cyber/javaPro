package days08;

public class Ex04_02 {

	public static void main(String[] args) {
	
		// 1-2+3-4+5-6+7-8+9-10+=-5
		
		int sum = 0;
		boolean sw = true;
		for (int i = 1; i <= 10; i++) {
			if ( sw ) {
				System.out.printf("%d-", i);
				sum += i;
				//sw = false;
				
			}else {
				System.out.printf("%d+",i);
				sum -= i;
				//sw = true;
				
			}
			
			sw = !sw;
			
		}
	   System.out.printf("=%d",sum);
	}

}
