/**
 * Project: Lab 2 Monster Project
 * Purpose Details: Create and manage Monster objects using abstraction, inheritance, polymorphism, and enums
 * Course: IST 242
 * Author: Arbi Xhepa
 * Date Developed: 2026-05-30
 * Last Date Changed: 2026-05-30
 * Rev: 1
 */
public abstract sealed class Monster permits Dragon, Zombie, Vampire {

    private String name;
    private int health;
    private int level;
    private MonsterPower specialPower;

    // Constructor
    public Monster(String name, int health, int level) {
        this.name = name;
        this.health = health;
        this.level = level;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getLevel() {
        return level;
    }

    public MonsterPower getSpecialPower() {
        return specialPower;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setSpecialPower(MonsterPower specialPower) {
        this.specialPower = specialPower;
    }

    // Abstract method
    public abstract void specialPowers();
}