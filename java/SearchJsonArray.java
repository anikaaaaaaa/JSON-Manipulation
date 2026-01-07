import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class SearchJsonArray {
    public static void main(String[] args) throws IOException, ParseException {
        JSONObject jsonObject=(JSONObject) empObject(101);
        System.out.println(jsonObject);

    }
    public static JSONObject empObject( int a) throws IOException, ParseException {
        JSONParser jsonParser=new JSONParser();
        JSONArray jsonArray= (JSONArray) jsonParser.parse(new FileReader("./src/main/resources/ArrayList.json"));
        for(Object obj:jsonArray){
            JSONObject empObject= (JSONObject) obj;
            long b=(long)empObject.get("id");
            if(b==a){
                return empObject;
            }
        }
        return new JSONObject();
    }
}
