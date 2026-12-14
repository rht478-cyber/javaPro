package days15;

import com.utill.Graphic2D;

public class Ex07 {

	public static void main(String[] args) {
		/*
		 * [인터페이스]
		 * 1. 역할
		 * 		1) 두 객체를 연결하는 역할
		 * 		2) 다형성 구현하는 주된 기술
		 * 2. 선언 형식
		 *  [public] interface 인터페이스명{
		 *  	// 구성요소
		 * 		1) 상수 필드
		 * 		2) 추상 메서드
		 * 		3) 디폴트(default) 메서드
		 * 		4) 정적(static) 메서드
		 * }
		 * 3. 구현 클래스 ?
		 * 
		 * 
		 */

	} // main

}	// class

interface Ilotto{
	public abstract void generateLottoNumbers(int[][] lotto);
	void generateOneLottoNumbers(int[] lotto);
	boolean isDuplicateLottoNumber(int [] lotto, int n,int index);
	void printOneLottoNumbers(int[] lotto);
	void printLottoNumbers(int[][] lotto);
}

class LottoGame implements Ilotto{

	@Override
	public void generateLottoNumbers(int[][] lotto) {
		
		
	}

	@Override
	public void generateOneLottoNumbers(int[] lotto) {
		
		
	}

	@Override
	public boolean isDuplicateLottoNumber(int[] lotto, int n, int index) {
		
		return false;
	}

	@Override
	public void printOneLottoNumbers(int[] lotto) {
		
		
	}

	@Override
	public void printLottoNumbers(int[][] lotto) {
		
		
	}

}

