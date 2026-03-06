import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import javax.net.ssl.HttpsURLConnection;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class WMain {
	public static void main(String[] args) {

		// e7b1a57cd2158c8d195bfb24b7597bad
		// https://api.openweathermap.org/data/2.5/weather?q=Sapporo&appid=e7b1a57cd2158c8d195bfb24b7597bad

		// 자바로 원하는 결과만 출력 해보기
		Scanner sc = new Scanner(System.in);
		System.out.println("city: ");
		String city = sc.next();
		String url = "https://api.openweathermap.org/data/2.5/weather?q="+ city +"&appid=e7b1a57cd2158c8d195bfb24b7597bad&units=metric";
		// &units=metric
		try {
			URL u = new URL(url);
			HttpsURLConnection huc = (HttpsURLConnection) u.openConnection();
			InputStream is = huc.getInputStream();
			InputStreamReader isr = new InputStreamReader(is, "utf-8");

			// 웹에서 정보를 교환할때 문법이 정해져 있으면 좋겠다.(xml, json)
			// json parse -> 도구(lib)
			// mvn repository -> json- simple .jar
			// build path -> libs -> external 추가

			JSONParser jp = new JSONParser();
			JSONObject weather_date = (JSONObject) jp.parse(isr);
//			System.out.println(weather_date);

			// java script
			// {} 객체
			// [] 배열

			System.out.println(weather_date.get("name"));

			JSONObject sys = (JSONObject) weather_date.get("sys");
			System.out.println(sys.get("country"));

			JSONObject main = (JSONObject) weather_date.get("main");
			System.out.println(main.get("temp"));

			
			
			JSONArray weather = (JSONArray) weather_date.get("weather");// 배열[] Array접근
			JSONObject w = (JSONObject) weather.get(0);
			System.out.println(w.get("description"));

			
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
