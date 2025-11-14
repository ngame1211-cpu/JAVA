
class MyThread1 extends Thread {
	@Override
	public void run() {
		for(int i=0; i<=500; i++) {
			System.out.print(new String("-"));
			if(1%50 == 0) System.out.println();
			for(int j=0; j<100000; j++) {
				// 내용없음 - 공회전
			}
		}
	}
}

class MyThread2 extends Thread {
	@Override
	public void run() {
		for(int i=0; i<=500; i++) {
			System.out.print(new String("|"));
			if(1%50 == 0) System.out.println();
			for(int j=0; j<100000; j++) {
				// 내용없음 - 공회전
			}
		}
	}
}

public class ThreadTest04 {
	public static void main(String[] args) {
		// 쓰레드 생성
		MyThread1 t1 = new MyThread1();
		MyThread2 t2 = new MyThread2();
		
		// 우선순위 변경
		//t1.setPriority(1);
		//t2.setPriority(10);
		
		// 쓰레드 우선순위 확인
		System.out.println("t1: " + t1.getName() + ", 우선순위: " + t1.getPriority());
		System.out.println("t2: " + t2.getName() + ", 우선순위: " + t2.getPriority());
		
		// 쓰레드 실행
		t1.start();
		t2.start();
	}
}
