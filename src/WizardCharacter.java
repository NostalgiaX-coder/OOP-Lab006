public class WizardCharacter extends BaseCharacter implements Wizard {
    private final double maxMana = 50;
    private double mana = maxMana;
    /**
     * สร้างตัวละคร Wizard และกำหนดค่าเริ่มต้น
     * โดยมี Mana เริ่มต้น 50 หน่วย
     * @param name ชื่อตัวละคร ต้องไม่เป็น null
     */
    public WizardCharacter(String name) {
        super(name, 80, 15, 4, 7);
    }
    /**
     * @return ค่า Mana ปัจจุบันของตัวละคร
     */
    @Override
    public double getMana() {
        return mana;
    }
    /**
     * @return ค่า Mana สูงสุดของตัวละคร
     */
    @Override
    public double getMaxMana() {
        return maxMana;
    }
    /**
     * โจมตีเป้าหมายด้วยท่าพิเศษ
     * @param target ตัวละครที่ต้องการโจมตี ต้องไม่เป็น null
     * effects: ใช้ Mana 20 หน่วย และโจมตีเป้าหมาย
     * ด้วยพลังโจมตี 3 เท่า
     * ถ้า Mana น้อยกว่า 20 จะไม่มีอะไรเปลี่ยนแปลง
     */
    @Override
    public void specialAttack(Character target) {
        if (mana < 20) {
            return;
        }
        mana -= 20;
        target.takeDamage(getAttackPower() * 3);
    }
    /**
     * ใช้ความสามารถพิเศษเพื่อฟื้นฟู Mana
     * effects: เพิ่ม Mana 30 หน่วย
     * โดย Mana จะไม่เกินค่า Mana สูงสุด
     */
    @Override
    public void specialAbility() {
        mana = Math.min(mana + 30, maxMana);
    }
}
