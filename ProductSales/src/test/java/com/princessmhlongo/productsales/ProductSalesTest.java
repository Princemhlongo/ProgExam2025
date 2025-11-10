/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.princessmhlongo.productsales;

// ProductSalesTest.java

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Nqobile
 */
public class ProductSalesTest {

    public ProductSalesTest() {
    }

    private final ProductSales productSales = new ProductSales();
    private final int[][] testSalesData = {
        {300, 150, 700},
        {250, 200, 600}
    };

    @Test
    void CalculateTotalSales_ReturnsTotalSales() {
        // Arrange
        int expectedTotal = 300 + 150 + 700 + 250 + 200 + 600; // 2200

        // Act
        int actualTotal = productSales.TotalSales(testSalesData);

        // Assert
        assertEquals(expectedTotal, actualTotal, "Total sales should be 2200");
    }

    @Test
    void AverageSales_ReturnsAverageProductsSales() {
        // Arrange
        double expectedAverage = 2200.0 / 6; // 366.666...

        // Act
        double actualAverage = productSales.AverageSales(testSalesData);

        // Assert
        assertEquals(expectedAverage, actualAverage, 0.01, "Average sales should be approximately 366.67");
    }

    // Additional tests for maximum and minimum (optional but recommended)
    @Test
    void MaxSale_ReturnsMaximumSales() {
        // Arrange
        int expectedMax = 700;

        // Act
        int actualMax = productSales.MaxSale(testSalesData);

        // Assert
        assertEquals(expectedMax, actualMax, "Maximum sales should be 700");
    }

    @Test
    void MinSale_ReturnsMinimumSales() {
        // Arrange
        int expectedMin = 150;

        // Act
        int actualMin = productSales.MinSale(testSalesData);

        // Assert
        assertEquals(expectedMin, actualMin, "Minimum sales should be 150");
    }
}
