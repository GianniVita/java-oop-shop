package org.lessons.java.shop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

public class Product {

    public int productCode;
    public String productName;
    public String productDescription;
    public BigDecimal productPrice;
    public BigDecimal productVat;

   public Product(String productName, String productDescription, BigDecimal productPrice, BigDecimal productVat) {
    Random rand = new Random();
    this.productCode = rand.nextInt(999999);
    this.productName = productName;
    this.productDescription = productDescription;
    this.productPrice = productPrice;
    this.productVat = productVat;
   } 

   public BigDecimal getPriceNoVat(){
        return this.productPrice;
   }
   public BigDecimal getPriceWithVat() {
        if (productPrice != null && productVat != null) {
            return productPrice.add(productPrice.multiply(productVat)).setScale(2, RoundingMode.DOWN);
        }
        return null;
   }

   public String getFullProductName() {
    if (productName != null) {
        return productCode + "-" + productName;
    }
    return null;
   }

}