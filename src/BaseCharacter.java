public abstract class BaseCharacter implements Character {
    private final String name;
    private double maxHP;
    private double currentHP;
    private double attackPower;
    private double defense;
    private double speed;

    private Accessory[] equipment = new Accessory[2];
    private int equipmentCount = 0;

    protected BaseCharacter(String name, double hp, double attackPower, double defense, double speed){
        this.name = name;
        this.maxHP = hp;
        this.currentHP = hp;
        this.attackPower = attackPower;
        this.defense = defense;
        this.speed = speed;
    }
    @Override
    public String getName(){
        return name;
    }
    @Override
    public double getMaxHP(){
        return maxHP;
    }
    @Override
    public double getCurrentHP(){
        return currentHP;
    }
    @Override
    public double getAttackPower(){
        return attackPower;
    }
    @Override
    public double getDefense(){
        return defense;
    }
    @Override
    public double getSpeed(){
        return speed;
    }
    @Override
    public void attack(Character target){
        target.takeDamage(getAttackPower());
    }
    @Override
    public void takeDamage(double amount){
        double damage = Math.max(0, amount - getDefense());
        currentHP = Math.max(0,currentHP-damage);
    }
    @Override
    public void equip(Accessory item) {
        for (int i = 0; i < equipmentCount; i++) {
            if (equipment[i] == item) {
                return;
            }
        }
        if (equipmentCount == equipment.length) {
            Accessory[] larger = new Accessory[equipment.length * 2];
            for (int i = 0; i < equipmentCount; i++) {
                larger[i] = equipment[i];
            }
            equipment = larger;
        }
        equipment[equipmentCount] = item;
        equipmentCount++;
        applyBonus(item, 1);
    }
    @Override
    public void unequip(Accessory item) {
        for (int i = 0; i < equipmentCount; i++) {
            if (equipment[i] == item) {
                int lastIndex = equipmentCount - 1;
                equipment[i] = equipment[lastIndex];
                equipment[lastIndex] = null;
                equipmentCount--;

                applyBonus(item, -1);
                currentHP = Math.min(currentHP, maxHP);
                return;
            }
        }
    }
    private void applyBonus(Accessory item, int direction) {
        maxHP += direction * item.getHealthBonus();
        attackPower += direction * item.getAttackBonus();
        defense += direction * item.getDefenseBonus();
        speed += direction * item.getSpeedBonus();
    }
}
