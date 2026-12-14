package days05;

public class Ex05_04 {

	public static void main(String[] args) {
		
		// 1: 0 1 2 3 4 5 6 7 8 9 개행
		// 2: 10                19 개행
		// 3: 20                29 개행   
		int lineNumber = 1;
		for (int i = 0; i <= 255 ; i++) {
			if( i%10 == 0) System.out.printf("%d: ", lineNumber++);
			System.out.printf("[%c]", i);
			if( i%10 == 9) System.out.println();
		}

	}

}
