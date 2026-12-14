package days15;

import days14.Employee;
import days14.Regular;
import days14.SalesMan;
import days14.Temp;

/**
 * @author oc
 * @date 2026. 12. 11. 오전 10:35:32
 * @subject 매개변수 다형성
 * @content
 */

public class Ex02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Regular emp1 = new Regular("조래현", "서울 강남구", "010-8572-5912", "2023-11-20", 
				100000);

		사원급여출력(emp1);

		SalesMan emp2 = new SalesMan("조래현", "서울 강남구", "010-8572-5912", 
				"2023-11-20", 100000, 20, 15000);
		// 사원급여출력(emp2);


		Temp emp3 = new Temp("조래현", "서울 강남구", "010-8572-5912", "2023-11-20", 
				20, 150000);
		//사원급여출력(emp3);
	}

	public static void 사원급여출력( Employee emp ) {
		
		if (emp instanceof SalesMan) {
			System.out.println("영업직 사원");
			
		} else if(emp instanceof Regular) {
			System.out.println("정규직 사원");
			
		} else if (emp instanceof Temp) {
			System.out.println("임시직 사원");
		}
			
		
		
		System.out.println( emp.getPay() );
		
	}
	/*public static void 사원급여출력( SalesMan emp ) {
		System.out.println( emp.getPay() ); 
		
		* if (emp instanceof SalesMan) {
			System.out.println("영업직 사원");
			
		} else if(emp instanceof Regular) {
			System.out.println("정규직 사원");
			
		} else if (emp instanceof Temp) {
			System.out.println("임시직 사원");
		}
			
		*
		*
		*/

}


