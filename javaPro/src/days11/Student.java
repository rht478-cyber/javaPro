package days11;

/**
 * @author oc
 * @date 2026. 12. 7. 오후 2:19:36
 * @subject days09 ex02 코딩 클래스 사용처리
 * @content student 클래스 : 한 학생 정보 저장 클래스
 *			studentManager 클래스 : 여러 명의 학생을 관리하는 클래스 (학생,성적,출력)
 *
 */

public class Student {



	public int no;
	public String name;
	public int kor, eng, mat, tot, rank;
	public double avg;
	
	public String getStudentInfo() {
			return String.format("[%d]\t%s\t%d\t%d\t%d\t%d\t%.2f\t%d"
	            , no, name, kor, eng, mat, tot, avg, rank);
	}

}


