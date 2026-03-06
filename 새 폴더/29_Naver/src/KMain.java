import java.beans.Encoder;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Scanner;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class KMain {
	public static void main(String[] args) {

		// https://dapi.kakao.com/v3/search/book
		// Authorization: KakaoAK 7adf24414d994e75ab2d75acee26ceb2
		// ${REST_API_KEY} => 플랫폼 키
		// 7adf24414d994e75ab2d75acee26ceb2

		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("book: ");
			String keybord = sc.next();
			keybord = URLEncoder.encode(keybord, "utf-8");

			String url = "https://dapi.kakao.com/v3/search/book?query=";
			url += keybord;

			URL u = new URL(url);
			HttpURLConnection huc = (HttpURLConnection) u.openConnection(); // casting 처리
			huc.addRequestProperty("Authorization", "KakaoAK 7adf24414d994e75ab2d75acee26ceb2");

			InputStream is = huc.getInputStream();
			InputStreamReader isr = new InputStreamReader(is, "utf-8");

			JSONParser jp = new JSONParser();
			JSONObject kakao_data = (JSONObject) jp.parse(isr);

			System.out.println(kakao_data);

			JSONArray list = (JSONArray) kakao_data.get("documents");// Array배열 -> for문
			for (int i = 0; i < list.size(); i++) {
				JSONObject book = (JSONObject) list.get(i);
				String title = (String) book.get("title");
				System.out.println("----------");
				System.out.println(book.get("title"));
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

	}
}
