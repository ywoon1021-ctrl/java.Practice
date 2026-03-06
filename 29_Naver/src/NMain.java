import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Scanner;

import javax.net.ssl.HttpsURLConnection;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class NMain {
	public static void main(String[] args) {

		// rr21wuQGIG2wUz8tkItJ
		// AUBmGRQGzp

		// https://openapi.naver.com/v1/search/book.json?query=영어

		// ?query=영어

		Scanner sc =new Scanner(System.in);
		try {
		System.out.print("what product: ");
		String keybord = sc.next();
		
		keybord = URLEncoder.encode(keybord, "utf-8");// 인코딩
		
		String url = "https://openapi.naver.com/v1/search/shop.json?query=";
		url += keybord;
		url += "&display=30";
		
		System.out.println(url); // 한글입력 안됨
		
		
		
			URL u = new URL(url);
			HttpsURLConnection huc = (HttpsURLConnection) u.openConnection();

			huc.addRequestProperty("X-Naver-Client-Id", "rr21wuQGIG2wUz8tkItJ");
			huc.addRequestProperty("X-Naver-Client-Secret", "AUBmGRQGzp");

			InputStream is = huc.getInputStream();
			InputStreamReader isr = new InputStreamReader(is, "utf-8");
			// json simple.jar
			JSONParser jp = new JSONParser();
			JSONObject naver_data = (JSONObject) jp.parse(isr);
			System.out.println(naver_data);

			JSONArray items = (JSONArray) naver_data.get("items");

			for (int i = 0; i < items.size(); i++) {
				JSONObject item = (JSONObject) items.get(i);
				String title = (String) item.get("title");
				// System.out.println(book.get("title"));
				title = title.replace("<b>", "");
				title = title.replace("</b>", "");
				
				System.out.println(i+1+"번\nproduct title\n" + title);
				
				System.out.println("최저가: " + item.get("lprice")); 
				System.out.println("상품 번호: " +item.get("productId")); 
				System.out.println("제조사: "+ item.get("maker")); 
				System.out.println("------------------");
			}

		} catch (Exception e) {
			e.printStackTrace();

			// 401 err 권한이 없다
			// 404 err 없다.
		}
	}
}
