package test;

import wearable.Color;
import wearable.Wearable;
import wearable.WearableComputer;
import wearable.WearableRobot;

public class WearableTest01 {
	public static void main(String[] args) {
		// 문제) 다형성을 구현하여, WearableRobot 2개와 WearableComputer 2개를 생성하여, 기능을 출력하시오.
		// - WearableRobot은 자신의 기능을 출력할 수 있도록 하시오.
		
		// 인스턴스 배열 1번
		/*	
		Wearable[] wearables = new Wearable[4];
		wearables[0] = new WearableRobot(1);
		wearables[1] = new WearableRobot(2);
		wearables[2] = new WearableComputer("철수");
		wearables[3] = new WearableComputer("영희");
		*/
		// 인스턴스 배열 2번
		Wearable[] wearables = new Wearable[] {
				new WearableRobot(Color.RED),
				new WearableRobot(Color.GREEN),
				new WearableRobot(5),
				new WearableComputer("철수"),
				new WearableComputer("영희"),
		};	
		// 출력 1번

		for(int i=0; i<wearables.length; i++) {
			if(wearables[i] instanceof WearableRobot) {
				System.out.println("★ " + ((WearableRobot)wearables[i]).toString());
			}
			wearables[i].putOn();
			wearables[i].putOff();
			System.out.println();
		}

		// 출력 2번
		/*
		for(Wearable w: wearables) {
			w.putOn();
			w.putOff();
			if(w instanceof WearableRobot) {
				System.out.println(((WearableRobot).w).toString());
			}
			if(w instanceof WearableComputer) {
				((WearableComputer).w).putOff();
			}
			System.out.println();
		}
		*/
		
	}
}
