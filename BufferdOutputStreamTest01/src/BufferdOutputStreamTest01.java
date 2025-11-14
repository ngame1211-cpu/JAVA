import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

// 해결책: 대용량의 파일을 읽고 쓸때 시간이 오래 걸리는 문제를 해결함.
// 파일 스트림에 대한 보조 스트림을 사용
public class BufferdOutputStreamTest01 {
	public static void main(String[] args) {
		FileInputStream fis = null;
		FileOutputStream fos = null;
		
		BufferedInputStream bis = null;
		BufferedOutputStream bos = null;
		
		try {
			// 파일 입출력 스트림 생성
			fis = new FileInputStream("E:/temp/eclipse.zip");
			fos = new FileOutputStream("E:/temp2/eclipse_copy.zip");
		
			// 보조 스트림 생성
			bis = new BufferedInputStream(fis);
			bos = new BufferedOutputStream(fos);
			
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
