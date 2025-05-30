/**
 * Cafe Shop Management System - Main Application Class
 * 
 * This is the main entry point for the Cafe Shop Management System application.
 * The system provides functionality for managing a cafe's operations including:
 * - Product management (adding, updating, removing items)
 * - Order processing
 * - Customer management
 * - Receipt generation
 * - Sales tracking and reporting
 * 
 * The application uses JavaFX for the user interface and follows the MVC pattern
 * with FXML for view definitions.
 * 
 * @author WINDOWS 11
 * @version 1.0
 */
package cafeshopmanagementsystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CafeShopManagementSystem extends Application {
    
    /**
     * Starts the JavaFX application by loading the main FXML view and displaying
     * the primary stage.
     * 
     * @param stage The primary stage for this application
     * @throws Exception If the FXML file cannot be loaded
     */
    @Override
    public void start(Stage stage) throws Exception {
        // Load the main FXML document
        Parent root = FXMLLoader.load(getClass().getResource("FXMLDocument.fxml"));
        
        // Create the main scene
        Scene scene = new Scene(root);
        
        // Configure and display the stage
        stage.setTitle("Cafe Shop Management System");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Main method that launches the JavaFX application.
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
