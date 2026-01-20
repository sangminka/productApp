package server;

import com.google.gson.Gson;
import dto.RequestDTO;
import dto.ResponseDTO;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.Map;

public class MyServer {
    public static void main(String[] args) {
        ProductService productService = new ProductService();
        try {
            Gson gson = new Gson();
            // 1. 20000 포트로 대기중...
            ServerSocket ss = new ServerSocket(20000);
            Socket socket = ss.accept();

            // 2. 새로운 소켓에 버퍼달기 (BR,BW)
            // BufferedReader
            InputStream in = socket.getInputStream();
            InputStreamReader ir = new InputStreamReader(in);
            BufferedReader br = new BufferedReader(ir);
            // BufferedWriter
            OutputStream out = socket.getOutputStream();
            OutputStreamWriter ow = new OutputStreamWriter(out);
            BufferedWriter bw = new BufferedWriter(ow);

            RequestDTO rqdto = new RequestDTO();
            ResponseDTO<Object> rsDto= new ResponseDTO<>();

            
            

            while(true){
                // 클라이언트로 받은 메시지
                String line = br.readLine(); // 엔터키까지 읽기

                // 클라이언트 연결 끊김 방어
                if (line == null) break;
                System.out.println(line);

                // exit 처리
                if ("exit".equals(line)) break;



                // 2. 파싱(json string -> object)
                RequestDTO req = gson.fromJson(line,RequestDTO.class);
                System.out.println(req);

                // 요청이 상세 요청일때
                if ("get".equals(req.getMethod()) && req.getQueryString() != null){
                    try {
                        Map<String, Object> qs = req.getQueryString();
                        int id =((Number) qs.get("id")).intValue();
                        // 3. 서비스 호출
                        Product product = productService.상품상세(id);
                        ResponseDTO res = new ResponseDTO<>("ok",product);

                        String resJson =gson.toJson(res);
                        // 4. 응답
                        bw.write(resJson);
                        bw.write("\n");
                        bw.flush();

                    } catch (Exception e) {
                        ResponseDTO res = new ResponseDTO<>(e.getMessage(), null);
                        bw.write(gson.toJson(res));
                        bw.write("\n");
                        bw.flush();
                    }

                    
                }
                // 요청이 post일때
                else if ("post".equals(req.getMethod()) && req.getQueryString() == null) {
                    try {
                        Map<String, Object> body = req.getBody();
                        String name = (String) body.get("name");
                        int price = ((Number) body.get("price")).intValue();
                        System.out.println(price);
                        int qty   = ((Number) body.get("qty")).intValue();
                        System.out.println(qty);

                        // 서비스 호출
                        productService.상품등록(name,price,qty);
                        ResponseDTO res = new ResponseDTO<>("ok",null);

                        // 4. 응답
                        String resJson =gson.toJson(res);
                        bw.write(resJson);
                        bw.write("\n");
                        bw.flush();

                    }catch (Exception e){
                        ResponseDTO res = new ResponseDTO<>(e.getMessage(), null);
                        bw.write(gson.toJson(res));
                        bw.write("\n");
                        bw.flush();

                    }

                }
                // 요청 Delete
                else if ("delete".equals(req.getMethod()) && req.getQueryString() != null) {

                    try {
                        //id 파싱
                        Map<String, Object> qs = req.getQueryString();
                        int id =((Number) qs.get("id")).intValue();
                        // 서비스 호출
                        productService.상품삭제(id);

                        // 4. 응답
                        ResponseDTO res = new ResponseDTO<>("ok",null);
                        String resJson =gson.toJson(res);
                        bw.write(resJson);
                        bw.write("\n");
                        bw.flush();

                    }catch (Exception e){
                        ResponseDTO res = new ResponseDTO<>(e.getMessage(), null);
                        bw.write(gson.toJson(res));
                        bw.write("\n");
                        bw.flush();
                    }



                }
                // 요청 get
                else if ("get".equals(req.getMethod()) && req.getQueryString() == null  && req.getBody() == null) {

                    try {
                        List<Product> list = productService.상품목록();

                        // 응답
                        ResponseDTO res = new ResponseDTO<>("ok",list);
                        String resJson =gson.toJson(res);
                        // 4. 응답
                        bw.write(resJson);
                        bw.write("\n");
                        bw.flush();
                    }catch (Exception e){
                        ResponseDTO res = new ResponseDTO<>(e.getMessage(), null);
                        bw.write(gson.toJson(res));
                        bw.write("\n");
                        bw.flush();
                    }
                    // 서비스 호출



                }


            }
            socket.close();
            ss.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
