package com.learning.patterns.memento;

import java.util.Stack;

// Memento Pattern - Captures and restores object's internal state
public class TextEditor {
    private String content;
    private EditorHistory history;
    
    public TextEditor() {
        this.content = "";
        this.history = new EditorHistory();
    }
    
    public void write(String text) {
        history.save(createMemento());
        content += text;
    }
    
    public void delete(int chars) {
        history.save(createMemento());
        if (chars <= content.length()) {
            content = content.substring(0, content.length() - chars);
        }
    }
    
    public String undo() {
        EditorMemento memento = history.undo();
        if (memento != null) {
            content = memento.getContent();
            return "Undo successful. Current content: " + content;
        }
        return "Nothing to undo";
    }
    
    public String redo() {
        EditorMemento memento = history.redo();
        if (memento != null) {
            content = memento.getContent();
            return "Redo successful. Current content: " + content;
        }
        return "Nothing to redo";
    }
    
    public String getContent() {
        return content;
    }
    
    private EditorMemento createMemento() {
        return new EditorMemento(content);
    }
}

// Memento class - stores state
class EditorMemento {
    private final String content;
    
    public EditorMemento(String content) {
        this.content = content;
    }
    
    public String getContent() {
        return content;
    }
}

// Caretaker class - manages mementos
class EditorHistory {
    private Stack<EditorMemento> undoStack;
    private Stack<EditorMemento> redoStack;
    
    public EditorHistory() {
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }
    
    public void save(EditorMemento memento) {
        undoStack.push(memento);
        redoStack.clear(); // Clear redo stack when new action is performed
    }
    
    public EditorMemento undo() {
        if (!undoStack.isEmpty()) {
            EditorMemento memento = undoStack.pop();
            redoStack.push(memento);
            return undoStack.isEmpty() ? new EditorMemento("") : undoStack.peek();
        }
        return null;
    }
    
    public EditorMemento redo() {
        if (!redoStack.isEmpty()) {
            EditorMemento memento = redoStack.pop();
            undoStack.push(memento);
            return memento;
        }
        return null;
    }
}
