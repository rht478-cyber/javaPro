package days13;

// 자동차 클래스 선언
public class Car {

	// 필드
	String name;
	String gearType;
	int door;
	// 객체 간의 관계 중: [집합 관계]  , has-a 관계
	// 결합력이 높은 코딩은 좋은 코딩이 아니다.
	// 왜? 
	// private Engine engine = new Engine();
	private Engine engine = null;

	// getter, setter
	public Engine getEngine() {
		return engine;
	}
	public void setEngine(Engine engine) {
		this.engine = engine;
	}

	// 생성자
	Car(){
	}
	
	Car(Engine engine){
		this.engine = engine;
	}
	
	// 메서드
	void speedUp(int fuel) {
		this.engine.moreFuel(fuel);
	}
	
	void speedDown(int fuel) {
		this.engine.lessFuel(fuel);
	}
	
	void stop() {
		this.engine.stop();
	}

}










