public abstract class BaseCharacter implements Character {
    private final String name;
    private double maxHP;
    private double currentHP;
    private double attackPower;
    private double defense;
    private double speed;

    private Accessory[] equipment = new Accessory[2];
    private int equipmentCount = 0;
    /**
     * สร้างตัวละครและกำหนดค่าเริ่มต้น
     * @param name ชื่อตัวละคร ต้องไม่เป็น null
     * @param hp พลังชีวิตสูงสุด ต้องมากกว่า 0
     * @param attackPower พลังโจมตี ต้องไม่ติดลบ
     * @param defense พลังป้องกัน ต้องไม่ติดลบ
     * @param speed ความเร็ว ต้องไม่ติดลบ
     */
    protected BaseCharacter(String name, double hp, double attackPower, double defense, double speed){
        this.name = name;
        this.maxHP = hp;
        this.currentHP = hp;
        this.attackPower = attackPower;
        this.defense = defense;
        this.speed = speed;
    }
    /**
     * @return ชื่อของตัวละคร
     */
    @Override
    public String getName(){
        return name;
    }
    /**
     * @return พลังชีวิตสูงสุดของตัวละครรวมโบนัสจากอุปกรณ์
     */
    @Override
    public double getMaxHP(){
        return maxHP;
    }
    /**
     * @return พลังชีวิตปัจจุบันของตัวละคร
     */
    @Override
    public double getCurrentHP(){
        return currentHP;
    }
    /**
     * @return พลังโจมตีรวมโบนัสจากอุปกรณ์
     */
    @Override
    public double getAttackPower(){
        return attackPower;
    }
    /**
     * @return พลังป้องกันรวมโบนัสจากอุปกรณ์
     */
    @Override
    public double getDefense(){
        return defense;
    }
    /**
     * @return ความเร็วรวมโบนัสจากอุปกรณ์
     */
    @Override
    public double getSpeed(){
        return speed;
    }
    /**
     * โจมตีตัวละครเป้าหมาย
     * @param target ตัวละครที่ต้องการโจมตี ต้องไม่เป็น null
     * effects: เป้าหมายได้รับความเสียหายตามพลังโจมตี
     * และความสามารถในการป้องกันของเป้าหมาย
     */
    @Override
    public void attack(Character target){
        target.takeDamage(getAttackPower());
    }
    /**
     * รับความเสียหายจากการโจมตี
     * @param amount ความเสียหายที่ได้รับ ต้องไม่ติดลบ
     * effects: HP ลดลงตามความเสียหายหลังหักพลังป้องกัน
     * โดย HP จะไม่ต่ำกว่า 0
     */
    @Override
    public void takeDamage(double amount){
        double damage = Math.max(0, amount - getDefense());
        currentHP = Math.max(0,currentHP-damage);
    }
    /**
     * สวมใส่อุปกรณ์ให้ตัวละคร
     * @param item อุปกรณ์ที่ต้องการสวมใส่ ต้องไม่เป็น null
     * และค่าโบนัสต้องไม่ติดลบและไม่เปลี่ยนแปลง
     * effects: เพิ่มค่าสถานะตามโบนัสของอุปกรณ์
     * โดย HP ปัจจุบันไม่เปลี่ยนแปลง
     * ถ้าใส่อุปกรณ์ชิ้นเดิมอยู่แล้วจะไม่มีอะไรเปลี่ยนแปลง
     */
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
    /**
     * ถอดอุปกรณ์ออกจากตัวละคร
     * @param item อุปกรณ์ที่ต้องการถอด ต้องไม่เป็น null
     * และค่าโบนัสต้องเหมือนตอนสวมใส่
     * effects: ลดค่าสถานะตามโบนัสของอุปกรณ์ที่ถอด
     * โดย HP ปัจจุบันจะไม่เกิน HP สูงสุด
     * ถ้าไม่ได้ใส่อุปกรณ์ชิ้นนั้นจะไม่มีอะไรเปลี่ยนแปลง
     */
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

    /**
     * เพิ่มหรือลดโบนัสจากอุปกรณ์
     * @param item อุปกรณ์ที่ต้องการใช้ค่าโบนัส ต้องไม่เป็น null
     * @param direction 1 คือเพิ่มโบนัส และ -1 คือลดโบนัส
     * effects: เปลี่ยนค่า HP สูงสุด พลังโจมตี
     * พลังป้องกัน และความเร็วตามโบนัสของอุปกรณ์
     */
    private void applyBonus(Accessory item, int direction) {
        maxHP += direction * item.getHealthBonus();
        attackPower += direction * item.getAttackBonus();
        defense += direction * item.getDefenseBonus();
        speed += direction * item.getSpeedBonus();
    }
}
