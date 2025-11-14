import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

// 보조 입출력 스트림을 간결하게 사용하는 방법
public class BufferdOutputStreamTest02 {
	public static void main(String[] args) {	
		BufferedInputStream bis = null;
		BufferedOutputStream bos = null;
		
		try {
			// 보조 스트림 생성 - 안에 파일 입출력 스트림 생성
			bis = new BufferedInputStream(new FileInputStream("E:/temp/eclipse.zip"));
			bos = new BufferedOutputStream(new FileOutputStream("E:/temp2/eclipse_copy.zip"));
			
			// 파일 복사
			int data = 0;
			long startTime = System.currentTimeMillis();
			while((data = bis.read()) != -1) {
				bos.write(data);
			}
			long endTime = System.currentTimeMillis();
			long diffTime = endTime - startTime;
			
			System.out.println("복사 시간: " + diffTime);
			System.out.println("파일 복사를 종료하였습니다.");
			
			// 보조 스트림 닫기 -> 자동으로 파일 입출력 스트림을 닫도록 주의
			bis.close();
			bos.close();
		
		} catch(FileNotFoundException e) {
			e.printStackTrace();
		} catch(IOException e) {
			e.printStackTrace();
		}
		
		//
	}
}