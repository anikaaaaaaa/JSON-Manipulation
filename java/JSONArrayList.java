import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class JSONArrayList {
    public static void main(String[] args) throws IOException, ParseException {
        JSONParser jsonParser = new JSONParser();
        JSONArray jsonArray=(JSONArray)jsonParser.parse(new FileReader("./src/main/resources/ArrayList.json"));
        JSONObject jsonObject=new JSONObject();
        jsonObject.put("name","Anika");
        jsonObject.put("age",15);
        jsonObject.put("Location","Dhaka");
        jsonArray.add(jsonObject);
        System.out.println(jsonObject);

        FileWriter fw=new FileWriter("./src/main/resources/ArrayList.json");
        fw.write(jsonArray.toJSONString());
        fw.flush();
        fw.close();


    }
}
