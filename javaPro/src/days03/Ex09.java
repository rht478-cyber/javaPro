package days03;

public class Ex09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		boolean gender;

		gender = false;
		gender = true;

		System.out.printf("성별: %b \n", gender); // 정상 출력: 성별: true

		boolean condition = 3 > 5; // 3은 5보다 크지 않으므로 false가 저장됨

		// 수정 전: System.out.printf("조건은 : %b \n,condition "); -> condition이 따옴표 안에 있음!
		// 수정 후: \n 뒤에서 따옴표를 닫고 콤마(,) 뒤에 변수를 적어야 합니다.
		System.out.printf("조건은 : %b \n", condition); // 정상 출력: 조건은 : false

		
		
		
	}

}
