package days02;

public class Ex11 {

	public static void main(String[] args) {
		
		// 1. 학생의 이름을 저장할 변수 선언
	    String name = "이창익";
	    
	    // 2. 국어, 영어, 수학 점수를 저장할 변수 선언
	    byte kor = 98, eng = 37, mat = 53;
	    
	    // 3. 3과목의 총점과 평균 계산
	    short tot = (short)(kor + eng + mat);
	    double avg = (double)tot / 3;

	    // println -> printf 로 수정
	    System.out.printf("이름: %s, 국어: %d, 영어: %d, 수학: %d, 총점: %d, 평균: %f\n", name, kor, eng, mat, tot, avg);
	}
}



