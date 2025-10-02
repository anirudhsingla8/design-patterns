package com.learning.patterns.state;

// State Pattern - Allows object to alter behavior when internal state changes
public class VendingMachine {
    private State currentState;
    private int inventory = 5;
    private double collectedMoney = 0;
    
    public VendingMachine() {
        currentState = new IdleState(this);
    }
    
    public void setState(State state) {
        this.currentState = state;
    }
    
    public String insertMoney(double amount) {
        return currentState.insertMoney(amount);
    }
    
    public String selectProduct() {
        return currentState.selectProduct();
    }
    
    public String dispenseProduct() {
        return currentState.dispenseProduct();
    }
    
    public String cancelTransaction() {
        return currentState.cancelTransaction();
    }
    
    public int getInventory() { return inventory; }
    public void setInventory(int inventory) { this.inventory = inventory; }
    public double getCollectedMoney() { return collectedMoney; }
    public void setCollectedMoney(double money) { this.collectedMoney = money; }
}

// State interface
interface State {
    String insertMoney(double amount);
    String selectProduct();
    String dispenseProduct();
    String cancelTransaction();
}

// Idle State - waiting for money
class IdleState implements State {
    private VendingMachine machine;
    
    public IdleState(VendingMachine machine) {
        this.machine = machine;
    }
    
    @Override
    public String insertMoney(double amount) {
        machine.setCollectedMoney(amount);
        machine.setState(new HasMoneyState(machine));
        return "Money inserted: $" + amount + ". Please select a product.";
    }
    
    @Override
    public String selectProduct() {
        return "Please insert money first.";
    }
    
    @Override
    public String dispenseProduct() {
        return "Please insert money and select a product first.";
    }
    
    @Override
    public String cancelTransaction() {
        return "No transaction to cancel.";
    }
}

// Has Money State - money inserted, waiting for selection
class HasMoneyState implements State {
    private VendingMachine machine;
    
    public HasMoneyState(VendingMachine machine) {
        this.machine = machine;
    }
    
    @Override
    public String insertMoney(double amount) {
        machine.setCollectedMoney(machine.getCollectedMoney() + amount);
        return "Additional money inserted. Total: $" + machine.getCollectedMoney();
    }
    
    @Override
    public String selectProduct() {
        if (machine.getInventory() > 0) {
            machine.setState(new DispensingState(machine));
            return machine.dispenseProduct();
        } else {
            return "Product out of stock. Returning money: $" + machine.getCollectedMoney();
        }
    }
    
    @Override
    public String dispenseProduct() {
        return "Please select a product first.";
    }
    
    @Override
    public String cancelTransaction() {
        double refund = machine.getCollectedMoney();
        machine.setCollectedMoney(0);
        machine.setState(new IdleState(machine));
        return "Transaction cancelled. Returning: $" + refund;
    }
}

// Dispensing State - product being dispensed
class DispensingState implements State {
    private VendingMachine machine;
    
    public DispensingState(VendingMachine machine) {
        this.machine = machine;
    }
    
    @Override
    public String insertMoney(double amount) {
        return "Please wait, dispensing product...";
    }
    
    @Override
    public String selectProduct() {
        return "Please wait, dispensing product...";
    }
    
    @Override
    public String dispenseProduct() {
        machine.setInventory(machine.getInventory() - 1);
        double change = machine.getCollectedMoney() - 2.0; // Product costs $2
        machine.setCollectedMoney(0);
        machine.setState(new IdleState(machine));
        
        String result = "Product dispensed!";
        if (change > 0) {
            result += " Change returned: $" + change;
        }
        return result;
    }
    
    @Override
    public String cancelTransaction() {
        return "Cannot cancel, product is being dispensed.";
    }
}

// Out of Stock State
class OutOfStockState implements State {
    private VendingMachine machine;
    
    public OutOfStockState(VendingMachine machine) {
        this.machine = machine;
    }
    
    @Override
    public String insertMoney(double amount) {
        return "Machine is out of stock. Money returned: $" + amount;
    }
    
    @Override
    public String selectProduct() {
        return "Machine is out of stock.";
    }
    
    @Override
    public String dispenseProduct() {
        return "Machine is out of stock.";
    }
    
    @Override
    public String cancelTransaction() {
        return "No transaction to cancel.";
    }
}
