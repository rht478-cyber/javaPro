package days05;

public class Ex01_3 {
	public static void main(String[] args) {

		int sum = 0;
		for (int i = 10; i >= 1; i--) {
			System.out.printf("%d+", i);
			
			sum += i;
			
		}
	
		System.out.printf("=%d", sum);
		
	} // <-- main 메서드 닫는 괄호


}