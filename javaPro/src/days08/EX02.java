package days08;

public class EX02 {

	public static void main(String[] args) {
		String card = "7655-8988-9234-5677";
		// 카드번호 찍히는 예제
		String [] cardArr = card.split("-");
		
		int index = (int)(Math.random()*4);
		
		cardArr[index] = "****";
		
		//System.out.printf("%s-%s-%s-%s\n", cardArr[0], cardArr[1], cardArr[2], cardArr[3] );
		System.out.printf("%s", String.join("-", cardArr) );
	}

}
