/**
 * Project: Lab 2 Monster Project
 * Purpose Details: Create and manage Monster objects using abstraction, inheritance, polymorphism, and enums
 * Course: IST 242
 * Author: Arbi Xhepa
 * Date Developed: 2026-05-30
 * Last Date Changed: 2026-05-30
 * Rev: 1
 */
public final class Dragon extends Monster {

    private String element;

    public Dragon(String name, int health, int level, String element) {
        super(name, health, level);
        this.element = element;
    }

    public String getElement() {
        return element;
    }

    public void setElement(String element) {
        this.element = element;
    }

    @Override
    public void specialPowers() {
        System.out.println(getName() + " uses FIRE BREATH!");
    }
}