package com.inventory.service;

import com.inventory.dao.ProductDAO;
import com.inventory.dao.TransactionDAO;
import com.inventory.model.Product;
import com.inventory.model.Transaction;

import java.util.List;

public class InventoryService {

    ProductDAO productDAO=new ProductDAO();
    TransactionDAO transactionDAO=new TransactionDAO();

    public void addProduct(String name,double price,int quantity){

        Product product=new Product(name,price,quantity);

        productDAO.addProduct(product);
    }

    public void showProducts(){

        List<Product> list=productDAO.getAllProducts();

        for(Product p:list){

            System.out.println(
                    p.getId()+" | "+
                    p.getName()+" | "+
                    p.getPrice()+" | "+
                    p.getQuantity()
            );

        }

    }

    public void purchaseStock(int productId,int quantity){

        List<Product> list=productDAO.getAllProducts();

        for(Product p:list){

            if(p.getId()==productId){

                int newQty=p.getQuantity()+quantity;

                productDAO.updateStock(productId,newQty);

                transactionDAO.recordTransaction(
                        new Transaction(productId,"PURCHASE",quantity)
                );

                System.out.println("Stock Updated");

            }

        }

    }

    public void sellProduct(int productId,int quantity){

        List<Product> list=productDAO.getAllProducts();

        for(Product p:list){

            if(p.getId()==productId){

                if(p.getQuantity()>=quantity){

                    int newQty=p.getQuantity()-quantity;

                    productDAO.updateStock(productId,newQty);

                    transactionDAO.recordTransaction(
                            new Transaction(productId,"SALE",quantity)
                    );

                    System.out.println("Sale Recorded");

                }else{

                    System.out.println("Insufficient Stock");

                }

            }

        }

    }

}