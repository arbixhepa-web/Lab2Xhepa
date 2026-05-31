/**
 * Project: Lab 2 Monster Project
 * Purpose Details: Create and manage Monster objects using abstraction, inheritance, polymorphism, and enums
 * Course: IST 242
 * Author: Arbi Xhepa
 * Date Developed: 2026-05-30
 * Last Date Changed: 2026-05-30
 * Rev: 1
 */
public class Main {

    public static void main(String[] args) {

        Monster monster1 = new Dragon("Draco", 100, 10, "Fire");
        Monster monster2 = new Zombie("Walker", 80, 5, 7);
        Monster monster3 = new Vampire("Vlad", 90, 8, 100);
        Monster monster4 = new Dragon("IceWing", 120, 12, "Ice");
        Monster monster5 = new Zombie("Rotter", 70, 4, 9);

        // Set special powers
        monster1.setSpecialPower(MonsterPower.FIRE_BREATH);
        monster2.setSpecialPower(MonsterPower.REGENERATION);
        monster3.setSpecialPower(MonsterPower.INVISIBILITY);
        monster4.setSpecialPower(MonsterPower.FLIGHT);
        monster5.setSpecialPower(MonsterPower.SUPER_STRENGTH);

        // Print characteristics
        Monster[] monsters = {
                monster1,
                monster2,
                monster3,
                monster4,
                monster5
        };

        for (Monster monster : monsters) {

            System.out.println("---------------");
            System.out.println("Name: " + monster.getName());
            System.out.println("Health: " + monster.getHealth());
            System.out.println("Level: " + monster.getLevel());
            System.out.println("Special Power: " + monster.getSpecialPower());

            monster.specialPowers();
        }
    }
}