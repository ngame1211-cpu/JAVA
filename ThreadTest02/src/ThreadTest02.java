
class MyThread extends Thread {
	@Override
	public void run() {
		// 사용자 정의 쓰레드 생성
		MyThread t1 = new MyThread();
		t1.start();
		
		// 메인 쓰레드
		long startTime = System.currentTimeMillis();
		for(int i=0; i<500; i++) {
			System.out.printf("%s", new String("|"));
			if(i%100 == 0) System.out.println();
		}
		System.out.println();
		long endTime = System.currentTimeMillis();
		long diffTime = endTime - startTime;
		System.out.println("소요 시간2: " + diffTime);
	}
}

public class ThreadTest02 {
	public static void main(String[] args) {
		// 사용자 정의 쓰레드 생성
		MyThread t1 = new MyThread();
		t1.start();
	}
}
