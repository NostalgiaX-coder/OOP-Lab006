public class AssassinCharacter extends BaseCharacter implements Assassin {
    private boolean dodging;
    /**
     * สร้างตัวละคร Assassin และกำหนดค่าเริ่มต้น
     * @param name ชื่อตัวละคร ต้องไม่เป็น null
     */
    public AssassinCharacter(String name) {
        super(name, 90, 18, 5, 12);
    }
    /**
     * โจมตีเป้าหมายด้วยท่าพิเศษ
     * @param target ตัวละครที่ต้องการโจมตี ต้องไม่เป็น null
     * effects: โจมตีเป้าหมายด้วยพลังโจมตี 2.5 เท่า
     * ก่อนหักพลังป้องกันของเป้าหมาย
     */
    @Override
    public void specialAttack(Character target) {
        target.takeDamage(getAttackPower() * 2.5);
    }
    /**
     * เปิดใช้งานความสามารถหลบหลีก
     * effects: สามารถหลบการโจมตีครั้งถัดไปได้
     * ถ้าเปิดใช้งานซ้ำจะไม่เพิ่มจำนวนครั้งที่หลบได้
     */
    @Override
    public void specialAbility() {
        dodging = true;
    }
    /**
     * รับความเสียหายจากการโจมตี
     * @param amount ความเสียหายที่ได้รับ ต้องไม่ติดลบ
     * effects: ถ้าเปิดใช้งานการหลบหลีก HP จะไม่ลดลง
     * และยกเลิกสถานะหลบหลีก
     * ถ้าไม่ได้เปิดใช้งาน จะรับความเสียหายตามปกติ
     * โดย HP จะไม่ต่ำกว่า 0
     */
    @Override
    public void takeDamage(double amount) {
        if (dodging) {
            dodging = false;
            return;
        }
        super.takeDamage(amount);
    }
}
