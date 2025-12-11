package datadriventesting;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadingDataFromJsonFile {

	public static void main(String[] args) throws IOException, ParseException {
		// TODO Auto-generated method stub
		
		JSONParser jsonparse=new JSONParser();
		FileReader reader=new FileReader("./src\\test\\resources\\commondata.json");
		Object javaobj=jsonparse.parse(reader);
		JSONObject obj=(JSONObject)javaobj;
		String value=obj.get("browser").toString();
		System.out.print(value);

	}

}
