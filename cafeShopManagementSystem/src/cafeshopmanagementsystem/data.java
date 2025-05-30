/**
 * Global Data Storage Class
 * 
 * This class serves as a central storage for global application state in the
 * Cafe Shop Management System. It contains static fields that can be accessed
 * throughout the application to maintain session information and current context.
 * 
 * Note: While using static fields for global state is convenient, it's generally
 * not recommended for larger applications. Consider using a proper state management
 * pattern for better maintainability in future versions.
 * 
 * @author WINDOWS 10
 * @version 1.0
 */
package cafeshopmanagementsystem;

public class data {
    
    /** Currently logged-in employee's username */
    public static String username;
    
    /** Current file path (used for image handling) */
    public static String path;
    
    /** Current date in string format */
    public static String date;
    
    /** Current transaction or record ID */
    public static Integer id;
    
    /** Current customer ID */
    public static Integer cID;
}
