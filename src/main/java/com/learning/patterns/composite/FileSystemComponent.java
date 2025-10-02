package com.learning.patterns.composite;

import java.util.ArrayList;
import java.util.List;

// Composite Pattern - Composes objects into tree structures
public abstract class FileSystemComponent {
    protected String name;
    
    public FileSystemComponent(String name) {
        this.name = name;
    }
    
    public abstract String display(int depth);
    public abstract int getSize();
    
    // Default implementations for composite operations
    public void add(FileSystemComponent component) {
        throw new UnsupportedOperationException("Cannot add to a file");
    }
    
    public void remove(FileSystemComponent component) {
        throw new UnsupportedOperationException("Cannot remove from a file");
    }
    
    public FileSystemComponent getChild(int index) {
        throw new UnsupportedOperationException("Cannot get child from a file");
    }
    
    protected String getIndent(int depth) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            indent.append("  ");
        }
        return indent.toString();
    }
}

// Leaf - File
class File extends FileSystemComponent {
    private int size;
    
    public File(String name, int size) {
        super(name);
        this.size = size;
    }
    
    @Override
    public String display(int depth) {
        return getIndent(depth) + "📄 " + name + " (" + size + " KB)";
    }
    
    @Override
    public int getSize() {
        return size;
    }
}

// Composite - Directory
class Directory extends FileSystemComponent {
    private List<FileSystemComponent> children;
    
    public Directory(String name) {
        super(name);
        this.children = new ArrayList<>();
    }
    
    @Override
    public void add(FileSystemComponent component) {
        children.add(component);
    }
    
    @Override
    public void remove(FileSystemComponent component) {
        children.remove(component);
    }
    
    @Override
    public FileSystemComponent getChild(int index) {
        return children.get(index);
    }
    
    @Override
    public String display(int depth) {
        StringBuilder result = new StringBuilder();
        result.append(getIndent(depth)).append("📁 ").append(name)
              .append(" (").append(getSize()).append(" KB)\n");
        
        for (FileSystemComponent component : children) {
            result.append(component.display(depth + 1));
            if (component instanceof File) {
                result.append("\n");
            }
        }
        
        return result.toString();
    }
    
    @Override
    public int getSize() {
        int totalSize = 0;
        for (FileSystemComponent component : children) {
            totalSize += component.getSize();
        }
        return totalSize;
    }
    
    public List<FileSystemComponent> getChildren() {
        return new ArrayList<>(children);
    }
}

// Example usage helper
class FileSystemBuilder {
    public static Directory createSampleFileSystem() {
        // Create root directory
        Directory root = new Directory("root");
        
        // Create subdirectories
        Directory documents = new Directory("documents");
        Directory images = new Directory("images");
        Directory videos = new Directory("videos");
        
        // Create files
        File readme = new File("README.md", 10);
        File config = new File("config.json", 5);
        
        // Documents
        File report = new File("report.pdf", 150);
        File presentation = new File("presentation.pptx", 300);
        
        // Images
        File photo1 = new File("vacation.jpg", 2048);
        File photo2 = new File("family.png", 1536);
        
        // Videos
        File movie = new File("movie.mp4", 4096000);
        
        // Build the tree structure
        root.add(readme);
        root.add(config);
        root.add(documents);
        root.add(images);
        root.add(videos);
        
        documents.add(report);
        documents.add(presentation);
        
        images.add(photo1);
        images.add(photo2);
        
        videos.add(movie);
        
        return root;
    }
}
