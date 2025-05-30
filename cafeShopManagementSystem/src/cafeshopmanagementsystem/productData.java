/**
 * Product Data Model Class
 * 
 * This class represents a product in the Cafe Shop Management System.
 * It contains all relevant information about a product including its
 * identification, pricing, stock information, and metadata.
 * 
 * The class provides two constructors:
 * 1. Full product details including stock and status (for inventory management)
 * 2. Order-specific details including quantity (for order processing)
 * 
 * @author WINDOWS 10
 * @version 1.0
 */
package cafeshopmanagementsystem;

import java.sql.Date;

public class productData {

    /** Unique database identifier for the product */
    private Integer id;
    
    /** Product's unique identifier code */
    private String productId;
    
    /** Name of the product */
    private String productName;
    
    /** Type/category of the product (e.g., "Beverage", "Food") */
    private String type;
    
    /** Current stock level */
    private Integer stock;
    
    /** Price of the product */
    private Double price;
    
    /** Status of the product (e.g., "Available", "Out of Stock") */
    private String status;
    
    /** Path or URL to product image */
    private String image;
    
    /** Date of product creation or last update */
    private Date date;
    
    /** Quantity in an order (used for order processing) */
    private Integer quantity;

    /**
     * Constructor for full product details (used in inventory management)
     * 
     * @param id Database identifier
     * @param productId Product's unique code
     * @param productName Name of the product
     * @param type Product category
     * @param stock Current stock level
     * @param price Product price
     * @param status Product availability status
     * @param image Product image path/URL
     * @param date Creation/update date
     */
    public productData(Integer id, String productId,
             String productName, String type, Integer stock,
             Double price, String status, String image, Date date) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.type = type;
        this.stock = stock;
        this.price = price;
        this.status = status;
        this.image = image;
        this.date = date;
    }
    
    /**
     * Constructor for order-specific product details
     * 
     * @param id Database identifier
     * @param productId Product's unique code
     * @param productName Name of the product
     * @param type Product category
     * @param quantity Quantity in order
     * @param price Product price
     * @param image Product image path/URL
     * @param date Order date
     */
    public productData(Integer id, String productId, String productName, 
            String type, Integer quantity, Double price, String image, Date date) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.type = type;
        this.price = price;
        this.image = image;
        this.date = date;
        this.quantity = quantity;
    }

    /** @return Database identifier */
    public Integer getId() {
        return id;
    }

    /** @return Product's unique code */
    public String getProductId() {
        return productId;
    }

    /** @return Name of the product */
    public String getProductName() {
        return productName;
    }
    
    /** @return Product category */
    public String getType() {
        return type;
    }

    /** @return Current stock level */
    public Integer getStock() {
        return stock;
    }

    /** @return Product price */
    public Double getPrice() {
        return price;
    }

    /** @return Product availability status */
    public String getStatus() {
        return status;
    }

    /** @return Product image path/URL */
    public String getImage() {
        return image;
    }

    /** @return Creation/update date */
    public Date getDate() {
        return date;
    }
    
    /** @return Quantity in order */
    public Integer getQuantity() {
        return quantity;
    }
}
