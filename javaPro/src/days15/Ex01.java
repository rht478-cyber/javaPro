package days15;

import days14.Employee;
import days14.Regular;
import days14.SalesMan;
import days14.Temp;

/**
 * @author oc
 * @date 2026. 12. 11. 오전 9:10:22
 * @subject 
 * @content 
 */

public class Ex01 {

	public static void main(String[] args) {
		// 추상 메서드
		// 추상 클래스
		// 추상화.
		// 추상클래스는 불완전한 클래스이기에 객체를 new 연산자로 생성할 수 없다.
		// X Employee emp1 = new Employee();


		// days14.Regular 생성자가 (String, String, String, String, int) 형태일 경우
/*[1]	Regular emp1 = new Regular("조래현", "서울 강남구", "010-8572-5912", "2023-11-20"
				, 100000);
		SalesMan emp2 = new SalesMan("조래현", "서울 강남구", "010-8572-5912", "2023-11-20", 
				100000, 20, 15000);
		Temp emp3 = new Temp("조래현", "서울 강남구", "010-8572-5912", "2023-11-20", 
				20, 150000);
		
			System.out.println( emp1.getPay());
			System.out.println( emp2.getPay());
			System.out.println( emp3.getPay()); */
		
		/* [2]
		Employee emp1 = new Regular("조래현", "서울 강남구", "010-8572-5912", "2023-11-20"
				, 100000);
		Employee emp2 = new SalesMan("조래현", "서울 강남구", "010-8572-5912", "2023-11-20", 
				100000, 20, 15000);
		Employee emp3 = new Temp("조래현", "서울 강남구", "010-8572-5912", "2023-11-20", 
				20, 150000); */
		
		// [3] 클래스 배열
		
		/*Employee [] emps = new Employee[3];
		
		emp[0] = new Regular("조래현", "서울 강남구", "010-8572-5912", "2023-11-20"
				, 100000);
		emp[1] = new SalesMan("조래현", "서울 강남구", "010-8572-5912", "2023-11-20", 
				100000, 20, 15000);
		emp[2] = new Temp("조래현", "서울 강남구", "010-8572-5912", "2023-11-20", 
				20, 150000);*/
		
		// [4] 클래스 배열 초기화
		Employee [] emps = {
				new Regular("조래현", "서울 강남구", "010-8572-5912", "2023-11-20"
						, 100000),
				new SalesMan("조래현", "서울 강남구", "010-8572-5912", "2023-11-20", 
						100000, 20, 15000),
				new Temp("조래현", "서울 강남구", "010-8572-5912", "2023-11-20", 
						20, 150000)
		};
		
		
		for (int i = 0; i < emps.length; i++) {
			System.out.println( emps[i].getPay());
			
		}
	} // main

} // class



