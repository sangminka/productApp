package client;

import com.google.gson.Gson;
import dto.RequestDTO;
import dto.ResponseDTO;

import java.io.*;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

public class MyClient {
    public static void main(String[] args) {
        try {
            RequestDTO rqdto = new RequestDTO();
            ResponseDTO<Object> rsDto= new ResponseDTO<>();

            // 1. Socket 연결
            Socket socket = new Socket("localhost", 20000);

            // 2. 키보드 입력 버퍼
            InputStream keyStream = System.in;
            InputStreamReader keyReader = new InputStreamReader(keyStream);
            BufferedReader keyBuf = new BufferedReader(keyReader);
            // 3. BW 버퍼
            OutputStream out = socket.getOutputStream();
            OutputStreamWriter ow = new OutputStreamWriter(out);
            BufferedWriter bw = new BufferedWriter(ow);

            // 4. BufferedReader
            InputStream in = socket.getInputStream();
            InputStreamReader ir = new InputStreamReader(in);
            BufferedReader br = new BufferedReader(ir);



            while(true){
                Gson gson = new Gson();

                // 요청
                // 입력받기
                System.out.println("요청을 입력해 주세요: get, get 번호, post, delete 번호");
                String keyboardData = keyBuf.readLine();
                // 빈입력 방지
                if (keyboardData == null || keyboardData.isBlank()) continue;

                // exit 처리
                if (keyboardData.equals("exit")) {
                    bw.write("exit\n");
                    bw.flush();
                    break;
                }


                // 요청 파싱
                String[] part = keyboardData.split(" ");
                String method = part[0];
                // get 상세보기
                if (method.equals("get") && part.length == 2){
                    Map<String, Object> qs = new HashMap<>();
                    qs.put("id",Integer.parseInt(part[1]));

                    // rqdto 저장
                    rqdto.setMethod(method);
                    rqdto.setQueryString(qs);
                    rqdto.setBody(null);

                }
                // post 저장 요청
                else if (method.equals("post")) {
                    // rqdto 저장
                    rqdto.setMethod(method);
                    rqdto.setQueryString(null);
                    Map<String, Object> body = new HashMap<>();

                    System.out.println("이름을 입력하세요");
                    String name = keyBuf.readLine();
                    System.out.println("가격을 입력하세요");
                    int price = Integer.parseInt(keyBuf.readLine());
                    System.out.println("수량을 입력하세요");
                    int qty = Integer.parseInt(keyBuf.readLine());

                    body.put("name",name);
                    body.put("price",price);
                    body.put("qty",qty);
                    rqdto.setBody(body);
                }
                // delete 삭제 요청
                else if (method.equals("delete") && part.length == 2) {

                    Map<String, Object> qs = new HashMap<>();
                    qs.put("id",Integer.parseInt(part[1]));

                    // rqdto 저장
                    rqdto.setMethod(method);
                    rqdto.setQueryString(qs);
                    rqdto.setBody(null);
                }
                // get 전체 조회
                else if (method.equals("get") && part.length == 1) {
                    // rqdto 저장
                    rqdto.setMethod(method);
                    rqdto.setQueryString(null);
                    rqdto.setBody(null);

                }

                String json = gson.toJson(rqdto);
                System.out.println(json);
                
                bw.write(json);
                bw.write("\n");
                bw.flush();




                // 응답
                String line = br.readLine();
                System.out.println("응답: " +line);
            }




        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}