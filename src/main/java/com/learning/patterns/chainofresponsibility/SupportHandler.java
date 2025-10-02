package com.learning.patterns.chainofresponsibility;

// Chain of Responsibility Pattern - Passes requests along a chain of handlers
public abstract class SupportHandler {
    protected SupportHandler nextHandler;
    protected SupportLevel level;
    
    public void setNextHandler(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
    }
    
    public String handleRequest(SupportTicket ticket) {
        if (canHandle(ticket)) {
            return processRequest(ticket);
        } else if (nextHandler != null) {
            return nextHandler.handleRequest(ticket);
        } else {
            return "No handler available for this request level: " + ticket.getLevel();
        }
    }
    
    protected abstract boolean canHandle(SupportTicket ticket);
    protected abstract String processRequest(SupportTicket ticket);
}

// Support Ticket
class SupportTicket {
    private String issue;
    private SupportLevel level;
    
    public SupportTicket(String issue, SupportLevel level) {
        this.issue = issue;
        this.level = level;
    }
    
    public String getIssue() { return issue; }
    public SupportLevel getLevel() { return level; }
}

// Support Levels
enum SupportLevel {
    BASIC, INTERMEDIATE, ADVANCED, CRITICAL
}

// Level 1 Support Handler
class Level1Support extends SupportHandler {
    public Level1Support() {
        this.level = SupportLevel.BASIC;
    }
    
    @Override
    protected boolean canHandle(SupportTicket ticket) {
        return ticket.getLevel() == SupportLevel.BASIC;
    }
    
    @Override
    protected String processRequest(SupportTicket ticket) {
        return "Level 1 Support: Handling basic issue - " + ticket.getIssue();
    }
}

// Level 2 Support Handler
class Level2Support extends SupportHandler {
    public Level2Support() {
        this.level = SupportLevel.INTERMEDIATE;
    }
    
    @Override
    protected boolean canHandle(SupportTicket ticket) {
        return ticket.getLevel() == SupportLevel.INTERMEDIATE;
    }
    
    @Override
    protected String processRequest(SupportTicket ticket) {
        return "Level 2 Support: Handling intermediate issue - " + ticket.getIssue();
    }
}

// Level 3 Support Handler
class Level3Support extends SupportHandler {
    public Level3Support() {
        this.level = SupportLevel.ADVANCED;
    }
    
    @Override
    protected boolean canHandle(SupportTicket ticket) {
        return ticket.getLevel() == SupportLevel.ADVANCED;
    }
    
    @Override
    protected String processRequest(SupportTicket ticket) {
        return "Level 3 Support: Handling advanced issue - " + ticket.getIssue();
    }
}

// Manager Support Handler
class ManagerSupport extends SupportHandler {
    public ManagerSupport() {
        this.level = SupportLevel.CRITICAL;
    }
    
    @Override
    protected boolean canHandle(SupportTicket ticket) {
        return ticket.getLevel() == SupportLevel.CRITICAL;
    }
    
    @Override
    protected String processRequest(SupportTicket ticket) {
        return "Manager: Handling critical issue - " + ticket.getIssue();
    }
}
