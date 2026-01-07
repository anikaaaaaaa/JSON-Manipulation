import org.json.simple.JSONObject;
import java.io.FileWriter;
import java.io.IOException;
public class Employee {
    public static void main(String[] args) throws IOException {
        JSONObject empobj = new JSONObject();
        empobj.put("name", "ema");
        empobj.put("age", 15);
        JSONObject addressobj = new JSONObject();
        addressobj.put("Thana","Dhaka City");
        addressobj.put("House",21);
        empobj.put("Address", addressobj);

        FileWriter fw = new FileWriter("./src/main/resources/employee.json");
        fw.write(empobj.toJSONString());
        fw.flush();
        fw.close();

    }
}