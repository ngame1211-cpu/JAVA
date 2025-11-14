import java.io.File;

public class FileTest01 {
	public static void main(String[] args) {
		// 파일의 정보 확인
		File file = new File("E:/temp/eclipse.zip");
		
		String fileName = file.getName();
		int idx = fileName.lastIndexOf(".");
		
		System.out.println("전체 파일명: " + fileName);
		System.out.println("파일의 종류(확장자): " + fileName.substring(idx+1));
		System.out.println("확장자를 제외한 파일명: " + fileName.substring(0, idx));
		System.out.println("전체 경로를 포함한 파일명: " + file.getPath());
		System.out.println("해당 파일이 있는 디렉토리(폴더)명: " + file.getParent());
		System.out.println("파일 크기: " + file.length() + " Byte");
		System.out.println("파일 크기: " + file.length() / 1024.0 + " KByte");
		System.out.println("파일 크기: " + file.length() / 1024.0 / 1024.0 + " MByte");
	}
}
