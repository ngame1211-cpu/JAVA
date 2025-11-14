import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

// 문제점: 대용량의 파일을 읽고 씀으로 시간이 아주 오래 걸림.
public class FileOutputStreamTest02 {
	public static void main(String[] args)  {
		FileInputStream fis = null;
		FileOutputStream fos = null;
		
		try {
			// 입출력 스트림 생성
			fis = new FileInputStream("E:/temp/eclipse.zip"); 
			fos = new FileOutputStream("E:/temp2/eclipse_copy.zip");
			
			// 파일 읽기 -> 파일 쓰기
			long startTime = System.currentTimeMillis();
			int data = 0, cnt = 0;
			while((data = fis.read()) != -1) {
				fos.write(data);
				System.out.println(++cnt);
			}
			long endTime = System.currentTimeMillis();
			long diffTime = endTime - startTime;
			System.out.println("복사 시간: " + diffTime + "ms");
			System.out.println("파일 복사를 종료하였습니다.");
			
			// 입출력 스트림 닫기
			fis.close();
			fos.close();
			
			} catch(FileNotFoundException e) {
				e.printStackTrace();
			} catch(IOException e) {
				e.printStackTrace();
			}
	}
}
