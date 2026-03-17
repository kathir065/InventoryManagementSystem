package com.inventory;

import com.inventory.service.InventoryService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        InventoryService service=new InventoryService();

        while(true){

            System.out.println("\nInventory Management System");
            System.out.println("1.Add Product");
            System.out.println("2.View Products");
            System.out.println("3.Purchase Stock");
            System.out.println("4.Sell Product");
            System.out.println("5.Exit");

            int choice=sc.nextInt();

            switch(choice){

                case 1:

                    System.out.println("Enter Name:");
                    String name=sc.next();

                    System.out.println("Enter Price:");
                    double price=sc.nextDouble();

                    System.out.println("Enter Quantity:");
                    int qty=sc.nextInt();

                    service.addProduct(name,price,qty);

                    break;

                case 2:

                    service.showProducts();
                    break;

                case 3:

                    System.out.println("Enter Product ID:");
                    int pid=sc.nextInt();

                    System.out.println("Enter Quantity:");
                    int pq=sc.nextInt();

                    service.purchaseStock(pid,pq);
                    break;

                case 4:

                    System.out.println("Enter Product ID:");
                    int sid=sc.nextInt();

                    System.out.println("Enter Quantity:");
                    int sq=sc.nextInt();

                    service.sellProduct(sid,sq);
                    break;

                case 5:
                    System.exit(0);

            }

        }

    }

}