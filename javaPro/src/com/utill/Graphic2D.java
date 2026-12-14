package com.utill;

public class Graphic2D {

	// 1) 길이와 모양을 모두 지정할 때
	public static void drawLine(int n, String style) {
		for (int i = 0; i < n; i++) {
			System.out.print(style);
		}
		System.out.println(); // 줄바꿈
	}

	// 2) 길이만 지정할 때 (Ex09에서 호출하는 메서드!)
	public static void drawLine(int n) {
		for (int i = 0; i < n; i++) {
			System.out.print("=");
		}
		System.out.println();
	}
	
	// 3) 기본 길이로 그릴 때
	public static void drawLine() {
		System.out.println("=-------------=");
	}
}

