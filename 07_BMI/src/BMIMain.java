import java.util.Scanner;

public class BMIMain {
	public static void main(String[] args) throws InterruptedException {
		// BMI(체질 질량 지수를 구하는 프로그램)
		//
		// 1. 필요값 키 체중 이름
		// 2. 계산식
		// BMI = 체중 / [키*키(m)]
		// 3. 판정
		// 저 체 중 18.5미만
		// 정 상 18.5이상 ~ 22.9이하
		// 비만전단계 23이상 ~ 24.9이하
		// 1단계 비만 25이상 ~ 29.9이하
		// 2단계 비만 30이상 ~ 34.9이하
		// 3단계 비만 35이상
		// 4. 결과 출력 (소수점 1~2자리까지만)
		// BMI 지수
		// OO님 당신은 OO 입니다.
		Scanner sc = new Scanner(System.in);
		System.out.println("이름을 입력하시오:");
		String name = sc.next();
		System.out.println("키를 입력하시오(cm):");
		int height = sc.nextInt();
		System.out.println("체중을 입력하시오(kg):");
		int weight = sc.nextInt();

		double m = height / 100.0;
		String c = null; // ""(emty srting) , 3단계 비만을 기본갑으로 잡고 마지막 else if를 날려도 됨

		double bmi = weight / (m * m); // cm를 m 로 바꿔줄것 95/3.13
		if (bmi < 18.5) {
			c = "저체중";
		} else if (bmi <= 22.9) {
			c = "정상";
		} else if (bmi <= 24.9) {
			c = "비만 전단계";
		} else if (bmi <= 29.9) {
			c = "1단계 비만";
		} else if (bmi <= 34.9) {
			c = "2단계 비만";
		} else if (bmi >= 5) {
			c = "3단계 비만";
		}

		System.out.print("계산중.");
		Thread.sleep(300);
		System.out.print(".");
		Thread.sleep(300);
		System.out.print(".");
		Thread.sleep(300);
		System.out.print(".");
		Thread.sleep(300);
		System.out.print(".");
		Thread.sleep(300);
		System.out.print(".\n");

		// Thread > 분기

		System.out.printf("BMI지수:%.2f\n", bmi);
		System.out.println("\"" + name + "\"" + "님은 " + "\"" + c + "\"" + " 입니다.");

		System.out.println("입력하면 종료");
		sc.next();

	}
}
