package days03;

public class Ex02 {
	
public static void main(String[] args) {
		//char(유니코드 2 바이트)
		//[][][][][][][] [][][][][][][]
		// ASCII
			char grade = 'A';
			
//		System.out.printf("%c\n", grade);
//		System.out.printf("%d\n", (int)grade);
		System.out.printf("%c(%d)\n", grade, (int)grade);
		System.out.printf("%c(%d)\n", 'Z', (int)'Z');
		System.out.printf("%c(%d)\n", 'z', (int)'z');
		System.out.printf("%c(%d)\n", 'a', (int)'a');
		System.out.printf("%c\n", 'A'+32);
		System.out.printf("%c\n", 'j'-32);
			
		// 대문자 + 32 = 소문자, 소문자 - 32 = 대문자
			
		
		
	}
}
