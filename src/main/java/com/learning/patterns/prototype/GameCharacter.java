package com.learning.patterns.prototype;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

// Prototype Pattern - Creates objects by cloning existing instances
public class GameCharacter implements Cloneable {
    protected String name;
    protected int health;
    protected int mana;
    protected int level;
    protected List<String> skills;
    protected Map<String, Integer> stats;
    
    public GameCharacter() {
        this.skills = new ArrayList<>();
        this.stats = new HashMap<>();
    }
    
    public GameCharacter(String name, int health, int mana, int level) {
        this();
        this.name = name;
        this.health = health;
        this.mana = mana;
        this.level = level;
    }
    
    // Deep clone method
    @Override
    public GameCharacter clone() {
        try {
            GameCharacter cloned = (GameCharacter) super.clone();
            // Deep copy collections
            cloned.skills = new ArrayList<>(this.skills);
            cloned.stats = new HashMap<>(this.stats);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }
    
    public String getCharacterInfo() {
        return String.format("%s - Level %d | HP: %d, MP: %d | Skills: %s",
                           name, level, health, mana, skills);
    }
    
    @Override
    public String toString() {
        return getCharacterInfo();
    }
    
    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }
    public int getMana() { return mana; }
    public void setMana(int mana) { this.mana = mana; }
    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }
    public List<String> getSkills() { return skills; }
    public Map<String, Integer> getStats() { return stats; }
}

// Concrete Prototype 1 - Warrior
class Warrior extends GameCharacter {
    private String weaponType;
    
    public Warrior() {
        super();
        this.health = 150;
        this.mana = 50;
        this.level = 1;
        this.weaponType = "Sword";
        this.skills.add("Slash");
        this.skills.add("Shield Bash");
        this.stats.put("Strength", 15);
        this.stats.put("Defense", 12);
        this.stats.put("Intelligence", 5);
    }
    
    @Override
    public String getCharacterInfo() {
        return String.format("Warrior '%s' - Level %d | HP: %d, MP: %d | Weapon: %s | Skills: %s",
                           name, level, health, mana, weaponType, skills);
    }
    
    public String getWeaponType() { return weaponType; }
    public void setWeaponType(String weaponType) { this.weaponType = weaponType; }
}

// Concrete Prototype 2 - Mage
class Mage extends GameCharacter {
    private String spellSchool;
    
    public Mage() {
        super();
        this.health = 80;
        this.mana = 150;
        this.level = 1;
        this.spellSchool = "Fire";
        this.skills.add("Fireball");
        this.skills.add("Teleport");
        this.stats.put("Strength", 5);
        this.stats.put("Defense", 7);
        this.stats.put("Intelligence", 18);
    }
    
    @Override
    public String getCharacterInfo() {
        return String.format("Mage '%s' - Level %d | HP: %d, MP: %d | School: %s | Skills: %s",
                           name, level, health, mana, spellSchool, skills);
    }
    
    public String getSpellSchool() { return spellSchool; }
    public void setSpellSchool(String spellSchool) { this.spellSchool = spellSchool; }
}

// Concrete Prototype 3 - Rogue
class Rogue extends GameCharacter {
    private int stealthLevel;
    
    public Rogue() {
        super();
        this.health = 100;
        this.mana = 80;
        this.level = 1;
        this.stealthLevel = 10;
        this.skills.add("Stealth");
        this.skills.add("Backstab");
        this.stats.put("Strength", 10);
        this.stats.put("Defense", 8);
        this.stats.put("Intelligence", 12);
    }
    
    @Override
    public String getCharacterInfo() {
        return String.format("Rogue '%s' - Level %d | HP: %d, MP: %d | Stealth: %d | Skills: %s",
                           name, level, health, mana, stealthLevel, skills);
    }
    
    public int getStealthLevel() { return stealthLevel; }
    public void setStealthLevel(int stealthLevel) { this.stealthLevel = stealthLevel; }
}

// Prototype Registry/Manager
class CharacterRegistry {
    private Map<String, GameCharacter> prototypes;
    
    public CharacterRegistry() {
        this.prototypes = new HashMap<>();
        loadPrototypes();
    }
    
    private void loadPrototypes() {
        // Create and register base prototypes
        Warrior warrior = new Warrior();
        warrior.setName("Base Warrior");
        prototypes.put("warrior", warrior);
        
        Mage mage = new Mage();
        mage.setName("Base Mage");
        prototypes.put("mage", mage);
        
        Rogue rogue = new Rogue();
        rogue.setName("Base Rogue");
        prototypes.put("rogue", rogue);
        
        // Create elite versions
        Warrior eliteWarrior = new Warrior();
        eliteWarrior.setName("Elite Warrior");
        eliteWarrior.setLevel(10);
        eliteWarrior.setHealth(300);
        eliteWarrior.setMana(100);
        eliteWarrior.getSkills().add("Whirlwind");
        eliteWarrior.getStats().put("Strength", 25);
        prototypes.put("elite_warrior", eliteWarrior);
        
        Mage eliteMage = new Mage();
        eliteMage.setName("Elite Mage");
        eliteMage.setLevel(10);
        eliteMage.setHealth(150);
        eliteMage.setMana(300);
        eliteMage.getSkills().add("Meteor");
        eliteMage.getStats().put("Intelligence", 30);
        prototypes.put("elite_mage", eliteMage);
    }
    
    public GameCharacter createCharacter(String type, String name) {
        GameCharacter prototype = prototypes.get(type);
        if (prototype != null) {
            GameCharacter character = prototype.clone();
            character.setName(name);
            return character;
        }
        return null;
    }
    
    public void registerPrototype(String key, GameCharacter prototype) {
        prototypes.put(key, prototype);
    }
    
    public String listPrototypes() {
        StringBuilder result = new StringBuilder("Available prototypes:\n");
        for (Map.Entry<String, GameCharacter> entry : prototypes.entrySet()) {
            result.append("  - ").append(entry.getKey()).append(": ")
                  .append(entry.getValue().getCharacterInfo()).append("\n");
        }
        return result.toString();
    }
}

// Document prototype example
abstract class Document implements Cloneable {
    protected String title;
    protected String content;
    protected Map<String, String> metadata;
    
    public Document() {
        this.metadata = new HashMap<>();
    }
    
    @Override
    public Document clone() {
        try {
            Document cloned = (Document) super.clone();
            cloned.metadata = new HashMap<>(this.metadata);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }
    
    public abstract String getDocumentType();
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Map<String, String> getMetadata() { return metadata; }
}

class Report extends Document {
    private String department;
    
    public Report() {
        super();
        this.metadata.put("type", "report");
        this.metadata.put("format", "PDF");
    }
    
    @Override
    public String getDocumentType() {
        return "Report";
    }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}

class Letter extends Document {
    private String recipient;
    
    public Letter() {
        super();
        this.metadata.put("type", "letter");
        this.metadata.put("format", "DOCX");
    }
    
    @Override
    public String getDocumentType() {
        return "Letter";
    }
    
    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
}

class DocumentManager {
    private Map<String, Document> templates;
    
    public DocumentManager() {
        this.templates = new HashMap<>();
        loadTemplates();
    }
    
    private void loadTemplates() {
        Report monthlyReport = new Report();
        monthlyReport.setTitle("Monthly Report Template");
        monthlyReport.setContent("This is a monthly report for [MONTH]");
        monthlyReport.setDepartment("General");
        templates.put("monthly_report", monthlyReport);
        
        Letter businessLetter = new Letter();
        businessLetter.setTitle("Business Letter Template");
        businessLetter.setContent("Dear [RECIPIENT],\n\n[BODY]\n\nSincerely,\n[SENDER]");
        businessLetter.setRecipient("To Whom It May Concern");
        templates.put("business_letter", businessLetter);
    }
    
    public Document createDocument(String templateKey) {
        Document template = templates.get(templateKey);
        return template != null ? template.clone() : null;
    }
}
