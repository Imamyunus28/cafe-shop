/**
 * Customer Data Model Class
 * 
 * This class represents customer transaction data in the Cafe Shop Management System.
 * It stores information about customer orders including:
 * - Transaction identification
 * - Order total
 * - Transaction date
 * - Employee who processed the order
 * 
 * This class is primarily used for order tracking and receipt generation.
 * 
 * @author WINDOWS 10
 * @version 1.0
 */
package cafeshopmanagementsystem;

import java.sql.Date;

public class customersData {

    /** Unique database identifier for the transaction */
    private Integer id;
    
    /** Customer's unique identifier */
    private Integer customerID;
    
    /** Total amount of the transaction */
    private Double total;
    
    /** Date of the transaction */
    private Date date;
    
    /** Username of the employee who processed the transaction */
    private String emUsername;

    /**
     * Constructor for creating a new customer transaction record
     * 
     * @param id Database identifier for the transaction
     * @param customerID Customer's unique identifier
     * @param total Total amount of the transaction
     * @param date Date when the transaction occurred
     * @param emUsername Username of the employee who processed the transaction
     */
    public customersData(Integer id, Integer customerID, Double total,
             Date date, String emUsername) {
        this.id = id;
        this.customerID = customerID;
        this.total = total;
        this.date = date;
        this.emUsername = emUsername;
    }

    /** @return Database identifier for the transaction */
    public Integer getId() {
        return id;
    }

    /** @return Customer's unique identifier */
    public Integer getCustomerID() {
        return customerID;
    }

    /** @return Total amount of the transaction */
    public Double getTotal() {
        return total;
    }

    /** @return Date when the transaction occurred */
    public Date getDate() {
        return date;
    }

    /** @return Username of the employee who processed the transaction */
    public String getEmUsername() {
        return emUsername;
    }
}
