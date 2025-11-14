
// DayTest03
public class Day {
	// 멤버 변수
			private int year;
			private int month;
			private int date;
			
			// 생성자 오버로딩
			// 모든 멤버변수에 대한 매개변수를 갖는 생상자
			public Day(int year, int month, int date) {
				this.year = year;
				this.month = month;
				this.date = date;
			}
			// ★★★★★
			// 복사 생성자 - 인스턴스를 생성하여 값을 그대로 복사는 역할을 하는 생성자
			public Day(Day d) {
				this.year = d.year;
				this.month = d.month;
				this.date = d.date;
			}
			
		// setter
			public void setYear(int year) {
				this.year = year;
			}
			
			public void setMonth(int month) {
				this.month = month;
			}
			
			public void setDate(int date) {
				this.date = date;
			}
		// getter
			public int getYear() {
				return year;
			}
			
			public int getMonth() {
				return month;
			}
			
			public int getDate() {
				return date;
			}
			
			// year, month, date를 한꺼번에 초기화하는 메서드
			public void set(int year, int month, int date) {
				this.year = year;
				this.month = month;
				this.date = date;
			}
			
			// 요일 계산하는 메서드
			// 제라의 공식
			// 0:일, 1:월, 2:화, 3:수, 4:목, 5:금, 6:토,
			public int dayOfWeek() {
				int y = year;
				int m = month;
				int d = date;
				
				if(m == 1 || m == 2) {
					y--;
					m += 12;
				}
				
				return (y + y/4 - y/100 + y/400 + (13*m+8)/5 + d) % 7;
			}
		
			// 두 개의 날짜를 비교하는 메서드
			public boolean equalDay(Day d) {
				return this.year == d.year && this.month == d.month && this.date == d.date;
			}
			
	}