package days15;


/**
 * @author oc
 * @date 2026. 12. 11. 오후 12:05:21
 * @subject sealed 클래스 설명
 * @content == 봉인된 클래스
 *
 *			final 클래스
 *
 */

public class Ex04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

/*
final class Parent{}
class Child extends Parent {}
*/

sealed class Parent permits OnlySon{
	
	
}

non-sealed class OnlySon extends Parent{
	
}
/*
class SecondSon extends Parent{
	
}

class YoungestSon extends Parent{
	
}*/


