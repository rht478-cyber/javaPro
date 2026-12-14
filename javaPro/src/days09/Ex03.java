package days09;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;



/**
 * @author oc
 * @date 2026. 12. 3. 오후 2:04:23
 * @subject 
 * @content 정렬(Sort)
 *				ㄴ 특정 기준에 맞게 데이터를 열거하는 알고리즘
 *				ㄴ 오름차순 정렬( [Asc]ending Sort )
 *					1 2 3 4 5 6 7 8 9
 *					a b c d e f g h i
 *					가 나 다 라 마 바 사
 *					내림차순 정렬( [Desc]ending Sort )
 *				ㄴ  그 반대
 
 */				


public class Ex03 {
	public static void main(String[] args)  {
		
		int [] m = {3, 5, 2, 4, 1};
		System.out.println( Arrays.toString(m));
		Arrays.sort(m);
		bubbleeSort(m);
		
		System.out.println( Arrays.toString(m));

	}

	private static void bubbleeSort(int[] m) { 
		// TODO Auto-generated method stub
		
		for (int i = 0; i < m.length; i++) { // 행 갯수
		    for (int j = 0; j <= 3-i; j++) { // 열(별) 갯수
	            System.out.printf("%d-%d ",j, j+1);
	            if( m[j] > m[j+1] ) {
	               
	               System.out.print(" *** ");
	               int temp = m[j];
	               m[j] = m[j+1];
	               m[j+1] = temp;
	            }
	            System.out.println( Arrays.toString(m));
	         }
	         System.out.println();
			
		}
	}
}
