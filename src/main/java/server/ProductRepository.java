package server;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

//    Product product = new Product();
    Connection conn = DBConnection.getConnection();

    // 1. insert(String name, int price, int qty)
    public int insert(String name, int price, int qty){
        // 1. DBMS와 연결된 소켓


        String sql = "insert into product(name, price, qty) values(?,?,?)";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {
            // 2. 버퍼달기

            pstmt.setString(1, name);
            pstmt.setInt(2, price);
            pstmt.setInt(3, qty);


            // 3. 쿼리전송
            int result = pstmt.executeUpdate();
            return result;
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }
    // 2. deleteById(int id)
    public int deleteById(int id){
        // 1. DBMS와 연결된 소켓

        String sql = "delete from product where id=?";

        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // 2. 버퍼달기
            pstmt.setInt(1,id);

            // 3. 쿼리 저송
            int result = pstmt.executeUpdate();
            return result;
        } catch (SQLException e) {

            e.printStackTrace();
            return -1;
        }

    }
    // 3. findById(int id)
    public Product findById(int id){

        String sql = "select * from product where id = ?";

        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1,id);

            //조회해서 view로 응답
            ResultSet rs = pstmt.executeQuery();
            
            // 커서 내리기
            boolean isRow =rs.next();

//             행이 존재하면 프로젝션
            if (isRow){
                int c1 = rs.getInt("id");
                String c2 = rs.getString("name");
                int c3 = rs.getInt("price");
                int c4 = rs.getInt("qty");
                Product product = new Product(c1,c2,c3,c4);



                return product;
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;

    }
    // 4. findAll
    public List<Product> findAll(){
        List<Product> list = new ArrayList<>();
        String sql = "select * from product order by id desc";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // 조회해서 view로 응답밥기
            ResultSet rs = pstmt.executeQuery();



            // 행이 존재하면 프로젝션
            while (rs.next()){
                // rs를 자바오브젝트로 파싱
                int c1 = rs.getInt("id");
                String c2 = rs.getString("name");
                int c3 = rs.getInt("price");
                int c4 = rs.getInt("qty");
                Product store = new Product(c1,c2,c3,c4);
                list.add(store);

            }

            return list;



        } catch (SQLException e) {
            e.printStackTrace();
            return list;
        }


    }

}
