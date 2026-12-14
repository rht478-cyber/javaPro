package days15;

import days12.Point;

public class Ex09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	} //main

} // class

abstract class Unit {
	// 필드
	Point p; // 현재 유닛의 위치
	int currentHP;
	// 생성자
	// 메서드
}

// 땅,하늘,바다 유닛 구별 용도

class AirUnit extends Unit{
}
class GroundUnit extends Unit{
}

interface Movable{
	void move(int x, int y);
}

interface Attackable{
	void attack(Unit unit);

}

interface Fightable extends Movable, Attackable{

}

abstract class Fighter implements Fightable {

}
//수리 가능한 기계 유닛이라는 표시(딱지)용 빈 인터페이스
interface Repairable {}



class Tank extends GroundUnit implements Fightable, Repairable {
		
		public void repair(Repairable target) {
			if (target instanceof Tank) {
				Unit u = (Unit)target;
				
			}else if (target instanceof DropShip) {
				DropShip ds = (DropShip)target;
			}else {
				
			}
		
		
	}

	@Override
	public void attack(Unit unit) {
		// TODO Auto-generated method stub

	}

	@Override
	public void move(int x, int y) {
		// TODO Auto-generated method stub

	}

} // 탱크유닛 클래스


class Marine extends Unit implements Fightable {

	@Override
	public void move(int x, int y) {
		// 행진 기능 구현

	}

	@Override
	public void attack(Unit unit) {
		// 개인화기(총) 기능 구현

	}



} // 마린유닛 클래스

class DropShip extends AirUnit implements Movable{

	@Override
	public void move(int x, int y) {
		// 탱크,보병 태워서 수송하는 기능
	} // 수송선 유닛 클래스

interface Repairable{
	
}
	
} 

//
class SCV extends GroundUnit implements Fightable, Repairable{

	@Override
	public void move(int x, int y) {
		// 이동 가능 작업

	}

	@Override
	public void attack(Unit unit) {
		// 평타치는 것 구현

	}

} // SCV 유닛 클래스





