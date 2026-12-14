package days02;

// 이름 국어 영어 수학 총점과 평균점수
public class Ex10 {

	public static void main(String[] args) {
		
		String name = "조래현";
		byte kor = 98, mat = 75, eng = 100;
		int tot = kor + mat + eng;
		
		System.out.println(tot);
		
		// [형(Type)변환]
		// 1. 자동 형변환 : 2가지
		//   1) 첫 번째 경우
		int i = 100;
		byte j = 5;
		
		i = j;  // 작은 우측자료형은 큰 좌측자료형에 자동으로 형변환 된다. ( 대입 )
		System.out.println(i);
		
		//   2) 두 번째 경우
		System.out.println(i + j);  // 작은 자료형 연산 큰 자료형 -> 큰자료형
		
		// 2. 강제 형변환
		// short to = 298;
		// double avg = (double)to / 3;
		// System.out.println(avg);
		// short tot = (short) (kor + eng + mat);
	}
}

	      
	      
	      