/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.princessmhlongo.productsales;

/**
 *
 * @author Nqobile
 */
public class ProductSales implements IProductSales {

    // Calculates the total sales from the 2D array of product sales data
    @Override
    public int TotalSales(int[][] productSales) {
        int total = 0;

        // Iterate through each year
        for (int year = 0; year < productSales.length; year++) {
            // Iterate through each quarter in the current year
            for (int quarter = 0; quarter < productSales[year].length; quarter++) {
                total += productSales[year][quarter];
            }
        }

        return total;
    }

    // Calculates the average sales across all quarters and years
    @Override
    public double AverageSales(int[][] productSales) {
        int totalSales = TotalSales(productSales);
        int totalElements = 0;

        // Calculate total number of data points (years * quarters)
        for (int year = 0; year < productSales.length; year++) {
            totalElements += productSales[year].length;
        }

        // Avoid division by zero
        if (totalElements == 0) {
            return 0.0;
        }

        return (double) totalSales / totalElements;
    }

    //Finds the maximum sales value from all quarters and years
    @Override
    public int MaxSale(int[][] productSales) {
        // Initialize with the smallest possible integer value
        int max = Integer.MIN_VALUE;

        // Iterate through all years and quarters to find maximum value
        for (int year = 0; year < productSales.length; year++) {
            for (int quarter = 0; quarter < productSales[year].length; quarter++) {
                if (productSales[year][quarter] > max) {
                    max = productSales[year][quarter];
                }
            }
        }

        return max;
    }

    /**
     * Finds the minimum sales value from all quarters and years
     *
     * @param productSales 2D array of sales data
     * @return the lowest sales value found
     */
    @Override
    public int MinSale(int[][] productSales) {
        // Initialize with the largest possible integer value
        int min = Integer.MAX_VALUE;

        // Iterate through all years and quarters to find minimum value
        for (int year = 0; year < productSales.length; year++) {
            for (int quarter = 0; quarter < productSales[year].length; quarter++) {
                if (productSales[year][quarter] < min) {
                    min = productSales[year][quarter];
                }
            }
        }

        return min;
    }
}
