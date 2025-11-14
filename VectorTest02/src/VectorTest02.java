import java.util.Vector;

public class VectorTest02 {
	public static void main(String[] args) {
		// 2. generic taye
		// - 구체적인 타입, 일반화된 타입
		// - 단점: 여러가지 데이터타입을 저장할 수 없음, 한 가지 데이터타입만 저장할 수 있음.
		// - 장점: 반복문을 통해 처리할 때 에러가 발생하지 않음.
		Vector<Integer> v = new Vector<Integer>();
		
		// 오토박싱
		v.add(10); 
		v.add(20);
		v.add(30);
		v.add(40);
		
		// 박싱
		Integer ii = new Integer(50);
		v.add(ii);
		
		// 에러 : The method add(Integer) in the type Vector<Integer> is not applicable for the arguments (double)
		// v.add(3.14);
		
		int tot = 0;
		// 출력 1 - 기본 for문
		for(int i=0; i<v.size(); i++) {
			//tot += v.ger(i);
			
		}
	}
}
