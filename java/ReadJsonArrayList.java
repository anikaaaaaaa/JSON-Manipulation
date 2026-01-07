import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadJsonArrayList {
    public static void main(String[] args) throws IOException, ParseException {
        JSONParser jsonParser =new JSONParser();
        JSONArray jsonArray=(JSONArray) jsonParser.parse(new FileReader("./src/main/resources/ArrayList.json"));
        JSONObject jsonObject=(JSONObject) jsonArray.get(1);
        System.out.println(jsonObject);
        String a=jsonObject.get("name").toString();
        System.out.println(a);
    }
}
