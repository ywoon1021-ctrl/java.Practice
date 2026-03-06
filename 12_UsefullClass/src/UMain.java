
public class UMain {
	public static void main(String[] args) {

		String s = "안녕";
		String s2 = "안녕";

		System.out.println(s == s2);

		System.out.println("--------");
		String ss = new String("이제 한시간 반만...");
		System.out.println(ss);

		String ss2 = "이제 한시간 반만...";
		System.out.println(ss == ss2);
		System.out.println(ss.equals(ss2));
		
		// ss의 두번째 글자를 출력 하시오.
		System.out.println(ss.charAt(1));
		
		//  시가나오게하려면?
		System.out.println(ss.charAt(4));
		//ss 의 총 글자수?
		System.out.println(ss.length());
		
		// ss에서 '시'글자가 몇번째에 있나?=> 4
		System.out.println(ss.indexOf("시"));
		
		//ss에서 "."로 끝나는지? ==> true
		System.out.println(ss.endsWith("요"));
		
		//ss 에서 ㅋ로 시작하는가? ==> false
		System.out.println(ss.startsWith("이"));
		
		// 1. ss "한시간 반만" => '곧'
		System.out.println(ss.replace("한시간 반만", "곧"));
		//ss= ss.replace("한시간 반만", "곧");
		System.out.println(ss);
		
		// 2. ss 2~5번째 글자 까지 출력(제 한시)
		System.out.println(ss.substring(1, 5)); //
		
		//문자열 처리
		String fruits = "망고,바나나,딸기"; //csv
		String [] sss2 = fruits.split(",");
		for (String str : sss2) {
			System.out.println(str);
		}
		// 문자열 붙히기
		
		// 안좋은 방식 (java1.5ver 이라)
		String s1= "마";
		s1 += "지";
		s1 += "막";
		s1 += "시";
		s1 += "간";

		System.out.println(s1);
		
		// 좋은 방식
		StringBuffer sb = new StringBuffer();
		String s22 = "마";
		sb.append(s22);
		sb.append("지");
		sb.append("막");
		sb.append("시");
		sb.append("간");
		System.out.println(sb);
		System.out.println(sb.toString());
		
		StringBuilder sb2 = new StringBuilder();
		String s33 = "마";
		sb.append(s33);
		sb.append("지");
		sb.append("막");
		System.out.println(sb);
		System.out.println(sb.toString());
	
	
	
	}
}
