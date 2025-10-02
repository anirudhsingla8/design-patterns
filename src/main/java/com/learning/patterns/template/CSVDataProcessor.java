package com.learning.patterns.template;

/**
 * Concrete implementation of DataProcessor for CSV files
 */
public class CSVDataProcessor extends DataProcessor {
    
    @Override
    protected void readData() {
        System.out.println("Reading data from CSV file...");
        System.out.println("Parsing CSV format with comma delimiters");
    }
    
    @Override
    protected void processData() {
        System.out.println("Processing CSV data...");
        System.out.println("Converting CSV rows to objects");
    }
    
    @Override
    protected void saveData() {
        System.out.println("Saving processed CSV data to database...");
    }
    
    @Override
    protected void performCleanup() {
        System.out.println("Closing CSV file streams...");
        System.out.println("Clearing temporary CSV data from memory");
    }
}
