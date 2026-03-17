package com.inventory.dao;

import com.inventory.config.DBConnection;
import com.inventory.model.Transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransactionDAO {

    public void recordTransaction(Transaction t){

        try{

            Connection con=DBConnection.getConnection();

            String sql="INSERT INTO transactions(product_id,type,quantity) VALUES(?,?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,t.getProductId());
            ps.setString(2,t.getType());
            ps.setInt(3,t.getQuantity());

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }

    }

}