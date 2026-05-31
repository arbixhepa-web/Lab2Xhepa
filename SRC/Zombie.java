/**
 * Project: Lab 2 Monster Project
 * Purpose Details: Create and manage Monster objects using abstraction, inheritance, polymorphism, and enums
 * Course: IST 242
 * Author: Arbi Xhepa
 * Date Developed: 2026-05-30
 * Last Date Changed: 2026-05-30
 * Rev: 1
 */
public final class Zombie extends Monster {

    private int decayLevel;

    public Zombie(String name, int health, int level, int decayLevel) {
        super(name, health, level);
        this.decayLevel = decayLevel;
    }

    public int getDecayLevel() {
        return decayLevel;
    }

    public void setDecayLevel(int decayLevel) {
        this.decayLevel = decayLevel;
    }

    @Override
    public void specialPowers() {
        System.out.println(getName() + " uses REGENERATION!");
    }
}