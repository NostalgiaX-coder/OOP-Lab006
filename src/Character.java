public interface Character {
    String getName();
    double getMaxHP();
    double getCurrentHP();
    double getAttackPower();
    double getDefense();
    double getSpeed();

    void attack(Character target);
    void takeDamage(double amount);
    void equip(Accessory item);
    void unequip(Accessory item);
    void specialAttack(Character target);
    void specialAbility();
}
