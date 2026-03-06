import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;

public class UMain_02 {
	public static void main(String[] args) {
		// 시간 / 날짜

		Date d = new Date(); // 현재정보
		System.out.println(d);

		// Date => String
		// y M d h m s => m 겹침

		SimpleDateFormat sdf = new SimpleDateFormat("MM월 / dd일 hh:mm:ss");
		System.out.println(sdf.format(d));

		// String => Date
		String s2 = "01/11-22";
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM-yy");

		try {
			Date dd = sdf2.parse(s2);
			//String s = s2.toString();
			System.out.println(dd);
			//s=s+"asdfasdf";
//			System.out.println(s);

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Date, SimpleDateFormat 세트로 사용.
		// sdf.format() Date -> String
		// sdf.parse() String -> Date

		LocalDate now = LocalDate.now();
		System.out.println(now);
		System.out.println(now.getYear());
		System.out.println(now.getMonthValue());
		System.out.println(now.getMonth());
		System.out.println(now.getDayOfMonth());

		// 2026/02/05

		String test = now.getYear() + "/" + now.getMonthValue();
		System.out.println(test);

		System.out.println("---------");
		LocalDateTime time = LocalDateTime.now();
		System.out.println(time);

		LocalTime tt = LocalTime.now();
		System.out.println(tt);

		
		
		
		
	}
}
