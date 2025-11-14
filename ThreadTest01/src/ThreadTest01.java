
// 쓰레드 클래스
// - Thread 클래스를 상속하고 run() 메서드를 오버라이딩해야 함.
class MyThread1 extends Thread {
	@Override
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println(getName());
		}
	}
}

// 쓰레드 클래스
// - Runnable 인터페이스를 구현하고 run() 추상 메서드를 오버라이딩해야 함.
class MyThread2 implements Runnable {
	@Override
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println(Thread.currentThread().getName());
		}
	}
}

public class ThreadTest01 {
	public static void main(String[] args) {
		// 쓰레드 생성 방법 1번
		MyThread1 t1 = new MyThread1();
		// 쓰레드 생성 방법 2번
		Thread t2 = new Thread(new MyThread1());
		// 쓰레드 생성 방법 3번
		Thread t3 = new Thread(new MyThread2());
		
		// 사용 방법 -> Runnable 인터페이스 구현한 경우에는 제대로 실행이 되지 않음
		//t1.run();
		//t2.run();
		//t3.run(); // 제대로 결과를 출력하지 못함.
		
		// 해결책: 쓰레드의 메서드를 호출할 때는 run() 메서드 대신에 start() 메서드를 사용함.
		t1.start();
		t2.start();
		t3.start();
	}
}
