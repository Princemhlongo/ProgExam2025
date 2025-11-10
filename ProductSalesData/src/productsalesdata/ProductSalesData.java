/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package productsalesdata;

/**
 *
 * @author Nqobile
 */
public class ProductSalesData implements IProductSales {

   
        private int[][] productSales;
        private final int SALES_LIMIT = 500;

        public ProductSalesData() {
            this.productSales = new int[0][0];
        }

        public ProductSalesData(int[][] productSales) {
            this.productSales = productSales;
        }

       
        public int[][] getProductSales() {
            return productSales;
        }

        public void setProductSales(int[][] productSales) {
            this.productSales = productSales;
        }

        
        public int getTotalSales() {
            int total = 0;
            for (int[] yearSales : productSales) {
                for (int sale : yearSales) {
                    total += sale;
                }
            }
            return total;
        }

       
        public int getSalesOverLimit() {
            int count = 0;
            for (int[] yearSales : productSales) {
                for (int sale : yearSales) {
                    if (sale > SALES_LIMIT) {
                        count++;
                    }
                }
            }
            return count;
        }

        
        public int getSalesUnderLimit() {
            int count = 0;
            for (int[] yearSales : productSales) {
                for (int sale : yearSales) {
                    if (sale <= SALES_LIMIT) {
                        count++;
                    }
                }
            }
            return count;
        }


        public int getProductsProcessed() {
            return productSales.length;
        }

       
        public double getAverageSales() {
            if (productSales.length == 0) {
                return 0;
            }

            int totalSales = getTotalSales();
            int totalProducts = productSales.length * productSales[0].length;

            return (double) totalSales / totalProducts;
        }

    @Override
    public int[][] GetProductSales() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int[][] GetTotalSales() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int[][] GetSalesOverLimit() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int[][] GetSalesUnderLimit() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int[][] GetProductsProcessed() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public double GetAverageSales() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
