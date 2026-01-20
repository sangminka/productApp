import com.google.gson.Gson;
import dto.RequestDTO;

import java.util.HashMap;
import java.util.Map;

public class pratice {

    public static void main(String[] args) {

        RequestDTO rqdto = new RequestDTO();
        rqdto.setMethod("post");
        rqdto.setQueryString(null);
        Map<String, Object> body = new HashMap<>();
        body.put("name","오랜지");
        body.put("price",10000);
        body.put("qty",12);
        rqdto.setBody(body);


        Gson gson = new Gson();
        String json = gson.toJson(rqdto);

        System.out.println(json);

    }
}
