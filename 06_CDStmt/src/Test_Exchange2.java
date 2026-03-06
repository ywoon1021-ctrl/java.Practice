import java.util.Scanner;

public class Test_Exchange2 {
	public static void main(String[] args) {

		// 거스름돈 계산기

		// 유저 입력 받을 준비
		// 137,894
		// 5만, 만, 5천, 천원, 500, 100, 50, 10, 계산 불가 값
		Scanner sc = new Scanner(System.in);

        System.out.println("계산금액을 입력해주세요>");
        int money = sc.nextInt();

        sc.close();
        int unitCount, fiveUnitCount = 0, cashUnit = 10000;
        String label;

        while (money / 10 != 0) {
            label = cashUnit < 1000 ? "개" : "장";
            unitCount = 0;
            unitCount = money / cashUnit;	//만원대	
            money = money % cashUnit;	// 천원대
            
            fiveUnitCount = unitCount / 5; //5~
            unitCount = unitCount % 5;
            System.out.printf("%d원%d%s \n%d원%d%s\n", 5 
            * cashUnit, fiveUnitCount, label, cashUnit, unitCount, label);
            cashUnit = cashUnit / 10;
        }
        System.out.println("계산불가" + money % 10 + "원");
        
    }
}