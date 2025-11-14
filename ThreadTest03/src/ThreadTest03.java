import javax.swing.JOptionPane;

// 사용자 정의 쓰레드
class MyThread extends Thread {
	// 1초마다 반복문을 회전하도록 설정
	@Override
	public void run() {
		for(int i=10; i>0; i--) {
			System.out.println(i);
			try {
			Thread.sleep(1000);
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

public class ThreadTest03 {
	public static void main(String[] args) {
		// 사용자 정의 쓰레드
		MyThread t1 = new MyThread();
		t1.start();
		
		// 메인에서 쓰레드 생성
		String input = JOptionPane.showInputDialog("이름을 입력하시오.");
		System.out.println("당신의 이름은 " + input + "입니다.");
	}
}
