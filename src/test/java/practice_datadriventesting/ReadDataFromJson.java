package practice_datadriventesting;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


public class ReadDataFromJson 
{
	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException 
	{
		//parse jscon physical file into java object using Jsonparse class
		JSONParser parser = new JSONParser();
		Object obj = parser.parse(new FileReader("C:\\Users\\achut\\Downloads\\data\\appcommondata.json"));
		
		
		//convert java object into JsonObject
		JSONObject map = (JSONObject)obj;
		
		//get the value from JSONvalye using key
		System.out.println(map.get("url"));
		System.out.println(map.get("browser"));
		System.out.println(map.get("user"));
		System.out.println(map.get("password"));
		System.out.println(map.get("timeout"));
	}
}
