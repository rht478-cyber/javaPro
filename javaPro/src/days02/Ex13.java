package days02;

public class Ex13 {

	public static void main(String[] args) {
		
		// 1. 학생 이름 및 국어, 영어, 수학 점수 변수 선언
		String name = "조래현";
		byte kor = 98, eng = 75, mat = 100;
		
		// 2. 총점 계산 (byte끼리 더하면 int가 되므로 short로 강제 형변환)
		short tot = (short)(kor + eng + mat);
		
		// 3. 평균 계산 (정수/정수는 소수점이 버려지므로 double로 강제 형변환)
		double avg = (double)tot / 3;
		
		// 4. 서식 지정자(printf)를 이용한 출력 (%.2f는 소수점 둘째 자리까지)
		System.out.printf("이름: %s, 국어: %d, 영어: %d, 수학: %d, 총점: %d, 평균: %.2f\n",
				name, kor, eng, mat, tot, avg);
	}
}
