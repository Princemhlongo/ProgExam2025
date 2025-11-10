/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.princessmhlongo.productsales;

/**
 *
 * @author Nqobile
 */
public class ProductSalesMain {

    public static void main(String[] args) {

        int[][] productSales = {
            {300, 150, 700}, // Year 1 data: Q1, Q2, Q3
            {250, 200, 600} // Year 2 data: Q1, Q2, Q3 
        };

        // Create an instance of ProductSales to perform calculations
        ProductSales salesCalculator = new ProductSales();

        // Calculations
        int totalSales = salesCalculator.TotalSales(productSales);
        double averageSales = salesCalculator.AverageSales(productSales);
        int maxSales = salesCalculator.MaxSale(productSales);
        int minSales = salesCalculator.MinSale(productSales);

        // displays the product sales report exactly as shown in the image
        displaySalesReport(totalSales, averageSales, maxSales, minSales);
    }

    // displays the main sales report 
    private static void displaySalesReport(int total, double average, int max, int min) {
        System.out.println("PRODUCT SALES REPORT  - 2025");
        System.out.println("--------------------------");
        System.out.println("Total sales :    " + total);
        System.out.println("Average sales :  " + String.format("%.0f", average));
        System.out.println("Maximum sale :   " + max);
        System.out.println("Minimum sale :   " + min);
        System.out.println("---------------------------");
    }

}

