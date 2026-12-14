package days07;

import com.utill.Graphic2D;
import com.utill.MyCalendar;


/**
 * @author 
 * @date 2026. 12. 1. 오후 4:16:17
 * @subject 
 * @content
 */
public class Ex08_02 {

	public static void main(String[] args) {
		int count = 0;
		for (int i = 2000; i <= 2100; i++) {
			if( MyCalendar.isLeapYear(i) ) count++;
			System.out.printf("%d%s\n", i, MyCalendar.isLeapYear(i) ? "윤년" : "");
		}
		
		Graphic2D.drawLine(30);
		System.out.printf("2000~2100 윤년 횟수: %d\n", count);
		Graphic2D.drawLine(30);
		

	}

}
