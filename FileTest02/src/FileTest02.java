import java.io.File;
import java.io.IOException;

public class FileTest02 {
	public static void main(String[] args) {
		File f1 = new File("E:/temp/eclipse.zip");
		File f2 = new File("E:/temp/java_test");
		File f3 = new File("E:/temp");
		File f4 = new File("E:/temp/hello.txt");
		
		// 1. 파일인지의 여부
		String result = "";
		if(f1.isFile()) {
			result = "파일";
		} else {
			result = "디렉토리";
		}
		System.out.println(f1.getName() + "은 " + result + "입니다.");
		
		// 2. 디렉토리인지의 여부
		if(f3.isDirectory()) {
			result = "디렉토리";
		} else {
			result = "파일";
		}
		System.out.println(f3.getName() + "은 " + result + "입니다.");
		
		// 3. 파일의 존재 여부를 확인
		if(f4.exists()) {
			System.out.println(f4.getName() + "은 존재하는 파일입니다.");
		} else {
			System.out.println(f4.getName() + "은 존재하지 않는 파일입니다.");
		}
		
		if(f1.exists()) {
			System.out.println(f1.getName() + "은 존재하는 파일입니다.");
		} else {
			System.out.println(f1.getName() + "은 존재하지 않는 파일입니다.");
		}
		
		// 4. 디렉토리의 존재 여부를 확인
		if(f2.exists()) {
			System.out.println(f2.getName() + "은 존재하는 디렉토리입니다.");
		} else {
			System.out.println(f2.getName() + "은 존재하지 않는 디렉토리입니다.");
		}
		
		if(f3.exists()) {
			System.out.println(f3.getName() + "은 존재하는 디렉토리입니다.");
		} else {
			System.out.println(f3.getName() + "은 존재하지 않는 디렉토리입니다.");
		}
		
		// 5. 파일의 생성
		try {
			f4.createNewFile();
			System.out.println(f4.getName() + "파일을 생성하였습니다.");
		} catch(IOException e) {
			e.printStackTrace();
			System.out.println(f4.getName() + "파일을 생성에 실패하였습니다.");
		}
		
		// 6. 디렉토리의 생성
		f2.mkdir();
		System.out.println(f2.getName() + " 디렉토리를 생성하였습니다.");
		
		// 7. 파일명 변경
		// 123.txt 파일을 number.txt 파일로 파일명을 변경
		File f5 = new File("E:/temp/123.txt");
		File f6 = new File("E:/temp/number.txt");
		if(f5.renameTo(f6)) {
			System.out.println(f5.getName() + "에서 " + f6.getName() + "으로 파일명이 변경되었습니다.");
		} else {
			System.out.println("파일명 변경에 실패하였습니다.");
		}
		
		// 8. 파일이동
		File f7 = new File("E:/temp/java_test/number2.txt");
		if(f6.renameTo(f7)) {
			System.out.println("파일을 이동하고 이름을 변경하였습니다.");
		} else {
			System.out.println("파일을 이동에 실패하였습니다.");
		}
		
		// 9. 파일 삭제
		File f8 = new File("E:/temp/hello.txt");
		if(f8.delete()) {
			System.out.println(f8.getName() + "파일을 삭제하였습니다.");
		} else {
			System.out.println("파일을 삭제에 실패하였습니다..");
		}
		System.out.println("---------");
		
		// 10. 파일과 디렉토리에 대한 자세한 정보 확인
		File f9 = new File("E:/temp");
		String[] fileList = f9.list();
		
		for(String s : fileList) {
			File f = new File(f9, s); // 디렉토리 안의 각 디렉토리 및 파일
			long t = f.lastModified(); // 파일의 최종 변경 시간에 정보
			System.out.println(s + " | 파일 크기: " + f.length() + " | ");
			System.out.printf("최종 수정 일시: %tY년 %tb월 %td일 %ta요일 %tT\n", t, t, t, t, t);
		}
	}
}
