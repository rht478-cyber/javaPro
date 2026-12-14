package days15;

public class Ex05 {

	public static void main(String[] args) {
		
		// 업캐스팅, 매개변수 다형성 개념 설명..
//		StringBuffer seq = new StringBuffer();
//		StringBuffer sb = new StringBuffer(seq);

		Player player = new CDPlayer();
		
	} // main

} // class


abstract class Player{ // 선수,연주자, 참가자, [재생 장치]
	
	// 필드
	boolean pause;
	int currentPos;
	
	// 디폴트 생성자
	public Player() {}
	
	//메서드
	abstract void play(int pos);
	abstract void stop();
	
}

abstract class AudioPlayer extends Player{
    @Override
    void play(int pos) {
        System.out.println("추상 메서드 play를 재정의했다.");
    }

}

class CDPlayer extends AudioPlayer{
	
	@Override
    void stop() {
        System.out.println("추상 메서드 stop를 재정의했다.");
    }
	
}