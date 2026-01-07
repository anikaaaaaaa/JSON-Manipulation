import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileReader;
import java.io.IOException;


public class ReadEmployee {
    public static void main(String[] args) throws IOException, ParseException {
        JSONParser jsonparser=new JSONParser();
        JSONObject employee=(JSONObject) jsonparser.parse(new FileReader("./src/main/resources/employee.json"));

        JSONObject addressobj=(JSONObject) employee.get("Address");
        String a= addressobj.get("Thana").toString();
        System.out.println(a);
    }
}
