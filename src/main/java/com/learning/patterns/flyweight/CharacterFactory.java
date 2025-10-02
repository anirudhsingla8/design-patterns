package com.learning.patterns.flyweight;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

// Flyweight Pattern - Shares objects to support large numbers efficiently
public class CharacterFactory {
    private static final Map<Character, CharacterFlyweight> characterPool = new HashMap<>();
    
    public static CharacterFlyweight getCharacter(char character) {
        CharacterFlyweight flyweight = characterPool.get(character);
        
        if (flyweight == null) {
            flyweight = new ConcreteCharacter(character);
            characterPool.put(character, flyweight);
        }
        
        return flyweight;
    }
    
    public static int getPoolSize() {
        return characterPool.size();
    }
    
    public static void clearPool() {
        characterPool.clear();
    }
}

// Flyweight interface
interface CharacterFlyweight {
    void display(int fontSize, String fontFamily, String color, int position);
}

// Concrete Flyweight - stores intrinsic state
class ConcreteCharacter implements CharacterFlyweight {
    private final char character; // Intrinsic state - shared
    
    public ConcreteCharacter(char character) {
        this.character = character;
    }
    
    @Override
    public void display(int fontSize, String fontFamily, String color, int position) {
        // Extrinsic state - passed as parameters
        System.out.println(String.format(
            "Character: '%c' | Font: %s %dpt | Color: %s | Position: %d",
            character, fontFamily, fontSize, color, position
        ));
    }
}

// Document class that uses flyweights
class Document {
    private List<CharacterContext> characters;
    
    public Document() {
        this.characters = new ArrayList<>();
    }
    
    public void addCharacter(char c, int fontSize, String fontFamily, String color, int position) {
        CharacterFlyweight flyweight = CharacterFactory.getCharacter(c);
        characters.add(new CharacterContext(flyweight, fontSize, fontFamily, color, position));
    }
    
    public String display() {
        StringBuilder result = new StringBuilder();
        result.append("Document Content:\n");
        
        for (CharacterContext context : characters) {
            result.append(context.display()).append("\n");
        }
        
        result.append("\nMemory Statistics:\n");
        result.append("Total characters in document: ").append(characters.size()).append("\n");
        result.append("Unique character objects in pool: ").append(CharacterFactory.getPoolSize()).append("\n");
        result.append("Memory saved: ").append(characters.size() - CharacterFactory.getPoolSize())
              .append(" character objects\n");
        
        return result.toString();
    }
    
    // Inner class to store extrinsic state
    private static class CharacterContext {
        private CharacterFlyweight flyweight;
        private int fontSize;
        private String fontFamily;
        private String color;
        private int position;
        
        public CharacterContext(CharacterFlyweight flyweight, int fontSize, 
                              String fontFamily, String color, int position) {
            this.flyweight = flyweight;
            this.fontSize = fontSize;
            this.fontFamily = fontFamily;
            this.color = color;
            this.position = position;
        }
        
        public String display() {
            return String.format("Pos %d: Font=%s %dpt, Color=%s", 
                               position, fontFamily, fontSize, color);
        }
    }
}

// Forest example - another common Flyweight use case
class TreeFactory {
    private static Map<String, TreeType> treeTypes = new HashMap<>();
    
    public static TreeType getTreeType(String name, String color, String texture) {
        String key = name + "_" + color + "_" + texture;
        TreeType type = treeTypes.get(key);
        
        if (type == null) {
            type = new TreeType(name, color, texture);
            treeTypes.put(key, type);
        }
        
        return type;
    }
    
    public static int getTreeTypesCount() {
        return treeTypes.size();
    }
}

// Flyweight class for tree type
class TreeType {
    private String name;
    private String color;
    private String texture;
    
    public TreeType(String name, String color, String texture) {
        this.name = name;
        this.color = color;
        this.texture = texture;
    }
    
    public String draw(int x, int y) {
        return String.format("%s tree at (%d,%d) with %s color", name, x, y, color);
    }
}

// Context class for individual trees
class Tree {
    private int x;
    private int y;
    private TreeType type;
    
    public Tree(int x, int y, TreeType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }
    
    public String draw() {
        return type.draw(x, y);
    }
}

// Forest class managing many trees
class Forest {
    private List<Tree> trees = new ArrayList<>();
    
    public void plantTree(int x, int y, String name, String color, String texture) {
        TreeType type = TreeFactory.getTreeType(name, color, texture);
        Tree tree = new Tree(x, y, type);
        trees.add(tree);
    }
    
    public String draw() {
        StringBuilder result = new StringBuilder();
        result.append("Forest with ").append(trees.size()).append(" trees:\n");
        
        for (Tree tree : trees) {
            result.append("  ").append(tree.draw()).append("\n");
        }
        
        result.append("\nMemory optimization:\n");
        result.append("Total trees: ").append(trees.size()).append("\n");
        result.append("Unique tree types: ").append(TreeFactory.getTreeTypesCount()).append("\n");
        
        return result.toString();
    }
}
