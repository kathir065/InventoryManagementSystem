package com.inventory.dao;

import com.inventory.config.DBConnection;
import com.inventory.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public void addProduct(Product product) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO products(name,price,quantity) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,product.getName());
            ps.setDouble(2,product.getPrice());
            ps.setInt(3,product.getQuantity());

            ps.executeUpdate();

            System.out.println("Product Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public List<Product> getAllProducts(){

        List<Product> list=new ArrayList<>();

        try{

            Connection con=DBConnection.getConnection();

            Statement st=con.createStatement();

            ResultSet rs=st.executeQuery("SELECT * FROM products");

            while(rs.next()){

                Product p=new Product();

                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));
                p.setQuantity(rs.getInt("quantity"));

                list.add(p);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }

    public void updateStock(int productId,int quantity){

        try{

            Connection con=DBConnection.getConnection();

            String sql="UPDATE products SET quantity=? WHERE id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,quantity);
            ps.setInt(2,productId);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }

    }

}