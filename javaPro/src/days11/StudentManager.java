package days11;

import java.io.IOException;
import java.util.Scanner;

public class StudentManager {

   //   int n;
   //   int [] m = new int[30];
   //   
   //   public Student student = new Student();

   // 필드(fields)
   // 클래스 배열
   // public 자료형 [] 배열명 = new 자료형[배열크기];
   public Student [] students = new Student[30];  
   public int index = 0; // 입력받은 학생수, 배열의 인덱스값
   public char con = 'y';// 계속 여부 

   // 메서드(methods)
   // 1. 학생 입력 메서드
   public void inputStudents() throws IOException {
      
      Scanner scanner = new Scanner(System.in);
      
      String name;
      int kor, eng, mat, tot;
      double avg;
      int rank;

      do {

         System.out.printf("> 학생이름 입력: ", index+1);
         name = scanner.next();
         System.out.printf("> 국어점수 입력: ");
         kor = scanner.nextInt();
         System.out.printf("> 영어점수 입력: ");
         eng = scanner.nextInt();
         System.out.printf("> 수학점수 입력: ");
         mat = scanner.nextInt();         
         // 총점 , 평균 계산
         tot = kor + eng + mat;         
         avg = (double)tot / 3;
         
         // 객체저장
         // 배열저장
         Student student = new Student();
         student.no = index+1;
         student.name = name;
         student.kor = kor;
         student.eng = eng;
         student.mat = mat;
         student.tot = tot;
         student.avg = avg;
       
         students[index] = student;
         
         index++;

         // 입력 계속?  y/n
         System.out.print("> 입력 계속: ");
         con =(char)System.in.read();
         System.in.skip(System.in.available()); // 엔터 13,10 제거
      } while (con == 'Y' || con == 'y');

   }
   // 2. 학생 등수 처리 메서드
   public void processRank() {

	   
		for (int i = 0; i < index; i++) {     // 행 갯수
			students[i].rank = 1;
			for (int j = 0; j < index; j++) { // 열(별) 갯수
				if( students[i].tot < students[i].tot) {
					students[i].rank++;
				}         
			}
		}
		
   }
   // 3. 학생 출력 메서드
   public void outputStudents() {

	   
	   System.out.printf("[입력받은 학생수: %d명]\n", index);
		for (int i = 0; i < index; i++) {
			Student student = students[i]; 
			System.out.println(student.getStudentInfo());
		}

		
		
		
   }
} // class
