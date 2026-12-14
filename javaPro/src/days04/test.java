package days04;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class test {

	public static void main(String[] args) throws IOException {
		// 1. 키보드 입력 도구 장착
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		// 2. 손님의 키 입력받기
		System.out.print("손님의 키(cm)를 입력하세요: ");
		int height = Integer.parseInt(br.readLine());
		
		// 3. 놀이공원 기준표 공식 (120 이상 AND 180 이하)
		boolean isPass = (120 <= height && height <= 180);
		
		// 4. 자동 판별 결과 출력 (삼항 연산자 활용!)
		System.out.printf("판별 결과: %b (%s)\n", isPass, (isPass ? "탑승 가능" : "탑승 불가"));
	}

}
