package days08;

import com.utill.Graphic2D;

public class EX01 {

	public static void main(String[] args) {
		// 자료형 [] 변수명 = new 자료형[배열크기];
		int[] lotto = new int[6];

		generateLottoNumbers(lotto);
		printLottoNumber(lotto);
	}

	private static void printLottoNumber(int[] lotto) {
		Graphic2D.drawLine(23);
		System.out.printf("A 자 동 ");
		for (int i = 0; i < lotto.length; i++) {
			System.out.printf("%02d ", lotto[i]);
		}
		System.out.println();
		Graphic2D.drawLine(23);
	}

	private static void generateLottoNumbers(int[] lotto) {
		int index = 0;
		int n;

		while (index < lotto.length) {
			do {
				n = (int) (Math.random() * 45) + 1;
			} while (isDuplicateLottoNumber(lotto, n, index));

			lotto[index++] = n;
		}
	}

	public static boolean isDuplicateLottoNumber(int[] lotto, int n, int index) {
		for (int i = 0; i < index; i++) {
			if (lotto[i] == n) {
				return true;
			}
		}
		return false;
	}

}
