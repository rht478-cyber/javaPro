package days01;

// Alt + Shift + j

/**
 * @author oc
 * @date 2026. 11. 23. 오후 4:26:42
 * @subject 자바 프로그램의 기본 구조 설명
 * @content 1. 클래스 선언 부분
 * 			2. main 메서드 설명
 * 			  1) 기능: 프로그램의 시작, 종료하는 기능
 *            2) 매개	변수: String[] args
 *            3) 리턴값: X void
 * 			3. 화면 출력 코딩 설명
 */
public class Ex01 {

	
	public static void main(String[] args) {
		// 자바에서 문자열 앞/뒤 "문자열"
		// "    한 문자             'A' '한'
		// 실행문(statement) 뒤에는 명령 종결을 나타내는 세미콜론(;)을 찍는다.
		 System.out.println("조래현");
		 System.out.println(); // 개행(==줄바꿈)
		 System.out.println("임문교");
		 System.out.println('A');
		
		 //Alt + shift + A , ln과 print는 개행(줄바꿈) 여부의 차이다.
		 System.out.println("-------------------");
		 System.out.print("AAA" + '\n');
		 System.out.print("BBB");
		 System.out.print("CCC");
		 System.out.println("-".repeat(20) );
	}

}












/*
 * 
 * 1. 자바는 객체지향 프로그래밍 언어이기 때문에 반드시 하나의 클래스가 필요하다.
 * 2. 그 클래스는 시작 물건(개체)로 사용된다.
 * 3. 클래스이름은 첫문자는 반드시 대문자로 시작한다.
 * 4. 파일명은 클래스이름과 동일하다. Ex01 -> Ex01.java
 * 5. (암기) 자바에서 클래스를 선언하는 형식
 *    [접근지정자] [기타제어자] class            클래스이름{
	 *      public            키워드(예약어)         식별자(개발자,내가부여하는이름)
 *               (예약된용도로만사용가능 다른이름x)
 *    }
 * 6. (암기) 함수(메서드) 선언 형식    
 * [접근지정자] [기타제어자] 리턴자료형 메서드이름([매개변수...]) {
 *    // 실행문
 *    // 실행문
 *    // 실행문
 *    [return 반환값;]
 * }
 * 
 * 6-2. 함수 3가지 파악: 기능, 매개변수, 반환값(리턴값)
 * 
 * 7. 이 코딩 설명
 *   망치의 
 * 
 *   System.
 * 
 */
