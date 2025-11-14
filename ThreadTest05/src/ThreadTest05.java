
// 공유 기록판
class SyncBoard {
	private int tot = 0;
	
	// 문제점: 동시에 여러 개의 쓰레드가 이 영역에서 일을 처리하게 되면, 잘못된 결과가 발생할 가능성이 있음
	// 쓰레드를 사용할 때 발현되는 심각한 문제점
	// - 이 문제를 해결하지 못하면 쓰레드를 사용해서는 안됨.
	// 동기화가 되지 않은 영역(비동기화 영역) -> 임계 영역(ciritical section)
	/*
	public void add() {
		int n = tot;
		for(int i=0; i<10; i++) {
			Thread.yield();
		}
		n += 10;
		tot = n;
		System.out.println(Thread.currentThread().getName() + " : " + tot);
	}
}
*/
	// 해결책: 동기화된 영역으로 변경하면 됨
	// - 먼저 들어간 쓰레드 락을 걸고, 작업을 끝나면 락을 풀고 나오게 되면, 다음 쓰레드가 들어가서 작업을 함.
	// 방법1 - 동기화된 메서드 -> 메서드가 커지고 복잡해지면, 실행시간이 길어지게 되는 문제가 발생할 수 있음.
	/*
	public synchronized void add() {
		int n = tot;
		for(int i=0; i<10; i++) {
			Thread.yield();
		}
		n += 10;
		tot = n;
		System.out.println(Thread.currentThread().getName() + " : " + tot);
	}
}
*/
	// 방법2 - 동기화가 필요한 부분만 동기화 영역으로 설정 -> 2번의 문제점을 해결할 수 있음.
	public void add() {
		int n = tot;
		
		// 동기화된 영역 -> 특정 부분만 동기화
		synchronized(this) {
		for(int i=0; i<10; i++) {
			Thread.yield();
			}
		
		}
		n += 10;
		tot = n;
		System.out.println(Thread.currentThread().getName() + " : " + tot);
	}
}

// 일꾼 쓰레드
class WorkerThread extends Thread {
	private SyncBoard sb;
	
	public WorkerThread(String name, SyncBoard sb) {
		super(name);
		this.sb = sb;
	}
	
	@Override
	public void run() {
		for(int i=0; i<10; i++) {
			sb.add();
		}
	}
}

public class ThreadTest05 {
	public static void main(String[] args) {
		SyncBoard sb = new SyncBoard();
		
		// 쓰레드 생성
		WorkerThread wb1 = new WorkerThread("김연아", sb);
		WorkerThread wb2 = new WorkerThread("박찬호", sb);
		
		// 쓰레드 시작
		wb1.start();
		wb2.start();
		
		
	}
}
