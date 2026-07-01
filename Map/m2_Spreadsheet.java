// 3484. Design Spreadsheet

package Map;

import java.util.HashMap;

public class m2_Spreadsheet {
    class Spreadsheet {

    // A HashMap to store cell values.
    // Key = cell name like "A1", "B2"
    // Value = integer stored in that cell
    HashMap<String , Integer> mp = new HashMap<>();

    // Constructor: accepts number of rows (not used here, but could be for validation)
    public Spreadsheet(int rows) {
        // Nothing to initialize for now
    }
    
    // Set a specific cell (like "A1") to a given value
    public void setCell(String cell, int value) {
        mp.put(cell, value);    
    }
    
    // Reset a cell back to 0
    public void resetCell(String cell) {
        mp.put(cell, 0);
    }

    // Helper function to "solve" a token in a formula.
    // A token can either be:
    //   1. A number (like "5")
    //   2. A cell reference (like "A1")
    int solve(String s){
        // If the string starts with a digit → it's just a number
        if (Character.isDigit(s.charAt(0))) {
            return Integer.parseInt(s); // convert string to integer
        }

        // Otherwise, it's a cell reference → fetch from map
        // If the cell is not found, default to 0
        return mp.getOrDefault(s, 0);
    }
    
    // Evaluate a formula (example: "=A1+5+B2")
    public int getValue(String formula) {
        // Remove the '=' at the beginning
        formula = formula.substring(1);
        
        // Split formula into parts based on '+' sign
        // Example: "A1+5+B2" → ["A1", "5", "B2"]
        String[] parts = formula.split("\\+");
        
        int sum = 0;

        // Solve each part and accumulate the result
        for (String part : parts) {
            sum += solve(part);
        }

        // Return the computed sum
        return sum;
    }
}

/**
 * Usage Example:
 * 
 * Spreadsheet obj = new Spreadsheet(5);  // Create spreadsheet with 5 rows
 * obj.setCell("A1", 10);                 // Set A1 = 10
 * obj.setCell("B2", 20);                 // Set B2 = 20
 * 
 * int val1 = obj.getValue("=A1+B2");     // 30
 * int val2 = obj.getValue("=A1+5+B2");   // 35
 * 
 * obj.resetCell("A1");                   // Reset A1 → 0
 * int val3 = obj.getValue("=A1+B2");     // 20
 */

    public static void main(String[] args) {
        
    }
}
