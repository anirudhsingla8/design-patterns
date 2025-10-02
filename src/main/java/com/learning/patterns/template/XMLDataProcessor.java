package com.learning.patterns.template;

/**
 * Concrete implementation of DataProcessor for XML files
 */
public class XMLDataProcessor extends DataProcessor {
    
    @Override
    protected void readData() {
        System.out.println("Reading data from XML file...");
        System.out.println("Parsing XML structure with DOM parser");
    }
    
    @Override
    protected void processData() {
        System.out.println("Processing XML data...");
        System.out.println("Extracting data from XML nodes");
        System.out.println("Converting XML elements to domain objects");
    }
    
    @Override
    protected void saveData() {
        System.out.println("Saving processed XML data to database...");
    }
    
    /**
     * XML processor doesn't need validation as XML schema handles it
     */
    @Override
    protected boolean isValidationRequired() {
        return false; // XML schema validation is sufficient
    }
    
    @Override
    protected void performCleanup() {
        System.out.println("Closing XML parser...");
        System.out.println("Releasing DOM tree from memory");
    }
}
