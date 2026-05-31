/**
 * Project: Lab 2 Monster Project
 * Purpose Details: Create and manage Monster objects using abstraction, inheritance, polymorphism, and enums
 * Course: IST 242
 * Author: Arbi Xhepa
 * Date Developed: 2026-05-30
 * Last Date Changed: 2026-05-30
 * Rev: 1
 */
public final class Vampire extends Monster {

    private int bloodLevel;

    public Vampire(String name, int health, int level, int bloodLevel) {
        super(name, health, level);
        this.bloodLevel = bloodLevel;
    }

    public int getBloodLevel() {
        return bloodLevel;
    }

    public void setBloodLevel(int bloodLevel) {
        this.bloodLevel = bloodLevel;
    }

    @Override
    public void specialPowers() {
        System.out.println(getName() + " uses INVISIBILITY!");
    }
}