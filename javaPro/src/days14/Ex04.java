package days14;



/**
 * @author oc
 * @date 2026. 12. 10. 오후 2:03:07
 * @subject 
 * @content  *   
 *   1. 사원클래스(Employee): 사원이라면 공통적으로 가지고 있는 멤버들을 구현한 클래스
 *   2. 정규직클래스(Regular)
 *   3. 영업직클래스(SalesMan)
 *   4. 임시직클래스(Temp)
 *   [ 상속 계층도 ]

               Object            모든 클래스의 최상위 부모 클래스이다. 
                 ↑                
                Employee           
          ↑                  ↑
        Regular             Temp
          ↑
       SalesMan

       1. 상속성 정리
       2. 다형성 / 인터페이스
       3. 업캐스팅/ 다운캐스팅
       4. 오버로딩/ 오버라이딩
       5. 추상화(추상메소드, 추상클래스)
       6. this, super 키워드 설명
       7. final 키워드 설명.
       등등
 */

public class Ex04 {

	public static void main(String[] args) {
		// 1. Employee 사원 객체 생성
		/*	Employee emp1 = new Employee("조래현","서울 강남구", "010-1234-1234","2025-03-22");
		emp1.dispEmpInfo(); */

		/*	Regular emp2 = new Regular("임문교", "서울 영등포구", "010-8572-5912","2023-11-20"
				, 5000000);
		emp2.dispEmpInfo();
		System.out.println("정규직 사원 급여: " + emp2.getpay());
		 */

		//	부모타입 객체 = 자식 객체 생성
		// 1. 자동으로 형 변환
		// 2. 클래스의 형 변환 중에 업캐스팅( upcasting )
		/*Employee emp2 = new Regular("임문교", "서울 영등포구", "010-8572-5912","2023-11-20"
				, 5000000);
		emp2.dispEmpInfo(); */

		/*
		Regular emp3 = new SalesMan("조래현", "서울 강남구", "010-8572-5912", "2023-11-20", 
				100000, 20, 15000);
		emp3.dispEmpInfo();
		System.out.println("영업직 사원 급여: " + emp3.getpay());
		*/
		
		Employee emp4 = new Temp("조래현", "서울 강남구", "010-8572-5912", "2023-11-20", 
				20, 150000);
		
		// emp4.dispEmpInfo();
		// System.out.println("임시직 사업 급여:"+ emp4.getPay());
		
		// 다운캐스팅(downcasting) : 자동 형변환이 되지 않는다. 강제로 형변환을 해야 된다.
		// 클래스 간에 강제로 형변환을 할 때 () cast 연산자
		Temp emp = (Temp) emp4;





	} // main

} // class
