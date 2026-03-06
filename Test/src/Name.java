import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Name {

    public static void main(String[] args) {

        String[] item_name = {"초코파이","바나나우유","건포도","오렌지주스","초코에몽"};
        int[] price = {1000,2500,3300,25000,100};
        int[] num = {2,4,1,1,10};
        boolean[] taxFree = {true,true,false,true,true};

        int total = 0;
        int tax = 0;

        DecimalFormat df = new DecimalFormat("###,###");

        System.out.println("=========== 영수증 ===========");

        // 날짜 출력
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("일시: " + now.format(formatter));
        System.out.println("--------------------------------");

        for (int i = 0; i < item_name.length; i++) {

            int itemTotal = price[i] * num[i];
            total += itemTotal;

            if (!taxFree[i]) { // 과세 품목이면
                tax += itemTotal * 0.1;
            }

            String star = taxFree[i] ? "*" : "";

            System.out.printf("%d%s. %-10s %5d x %2d = %8s\n",
                    i+1,
                    star,
                    item_name[i],
                    price[i],
                    num[i],
                    df.format(itemTotal));
        }

        System.out.println("--------------------------------");

        System.out.println("합계금액 : " + df.format(total));
        System.out.println("세액(10%) : " + df.format(tax));
        System.out.println("총 결제금액 : " + df.format(total + tax));

        System.out.println("================================");
    }
}