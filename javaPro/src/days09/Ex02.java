package days09;

import java.io.IOException;
import java.util.Iterator;
import java.util.Scanner;

/**
 * @author oc
 * @date 2026. 12. 3. 오전 10:28:22
 * @subject 한 반에 30명의 학생 
 * @content 이름 국,영,수을 입력
 * 			총점, 평균을 계산
 * 			등수 처리까지하는 코딩
 */


public class Ex02 {
	public static void main(String[] args) throws IOException {
		Scanner scanner = new Scanner(System.in);

		String name; 
		int kor, mat, eng, tot;
		double avg;
		int rank;
		
		final int STUDENT_COUNT = 25;

		String [] names = new String[STUDENT_COUNT];
		int [] kors = new int[STUDENT_COUNT];
		int [] mats = new int[STUDENT_COUNT];
		int [] engs = new int[STUDENT_COUNT];
		int [] tots = new int[STUDENT_COUNT];
		double [] avgs = new double[STUDENT_COUNT];
		int [] ranks = new int[STUDENT_COUNT]; 

		int index = 0;
		char con = 'y';

		do {

			System.out.print("> 학생이름 입력:");
			name = scanner.next();
			names[index] = name;
			System.out.print("> 국어점수 입력:");
			kor = scanner.nextInt();
			kors[index] = kor;
			System.out.print("> 수학점수 입력:");
			mat = scanner.nextInt();
			mats[index] = mat;
			System.out.print("> 영어점수 입력:");
			eng = scanner.nextInt();
			engs[index] = eng;


			tot = kor + mat + eng;
			avg = (double)tot/3;

			tots[index] = tot;
			avgs[index] = avg;

			index++;

			//입력 계속? y/n
			System.out.print("> 입력 계속:");
			con = (char)System.in.read();
			System.in.skip(System.in.available());
		} while (con == 'Y' || con == 'y');

		// 들수 처리 코딩 추가

		for (int i = 0; i < index; i++) {     // 행 갯수
			ranks[i] = 1;
			for (int j = 0; j < index; j++) { // 열(별) 갯수
				if( tots[i] < tots[j]) {
					ranks[i]++;
				}         
			}
		}

		// 학생 정보 출력
		System.out.printf("[입력받은 학생수: %d명]\n", index);
		for (int i = 0; i < index; i++) {
			System.out.printf("[%d]번 이름:%s, 국어: %d, 수학: %d, 영어: %d, 총점: %d, 평균: %.2f, 등수: %d\n", i+1, names[i], kors[i], mats[i], engs[i], tots[i], avgs[i], ranks[i]);
		}

		System.out.println("end.");


	}
}
