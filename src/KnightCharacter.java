public class KnightCharacter extends BaseCharacter implements Knight {
    private boolean guarding;
    /**
     * สร้างตัวละคร Knight และกำหนดค่าเริ่มต้น
     * @param name ชื่อตัวละคร ต้องไม่เป็น null
     */
    public KnightCharacter(String name) {
        super(name, 120, 20, 10, 5);
    }
    /**
     * โจมตีเป้าหมายด้วยท่าพิเศษ
     * @param target ตัวละครที่ต้องการโจมตี ต้องไม่เป็น null
     * effects: เป้าหมายได้รับการโจมตีด้วยพลังโจมตี 2 เท่า
     * ก่อนหักพลังป้องกันของเป้าหมาย
     */
    @Override
    public void specialAttack(Character target) {
        target.takeDamage(getAttackPower() * 2);
    }
    /**
     * เปิดใช้งานความสามารถป้องกัน
     * effects: เพิ่มพลังป้องกัน 50% สำหรับการรับความเสียหายครั้งถัดไป
     * ถ้าเปิดใช้งานซ้ำ พลังป้องกันจะไม่เพิ่มขึ้นอีก
     */
    @Override
    public void specialAbility() {
        guarding = true;
    }
    /**
     * @return พลังป้องกัน 1.5 เท่า ถ้าเปิดใช้งานการป้องกัน
     * ถ้าไม่ได้เปิดใช้งาน จะคืนค่าพลังป้องกันตามปกติ
     */
    @Override
    public double getDefense() {
        return guarding ? super.getDefense() * 1.5 : super.getDefense();
    }
    /**
     * รับความเสียหายจากการโจมตี
     * @param amount ความเสียหายที่ได้รับ ต้องไม่ติดลบ
     * effects: HP ลดลงตามความเสียหายหลังหักพลังป้องกัน
     * โดย HP จะไม่ต่ำกว่า 0
     * และยกเลิกการป้องกันหลังรับการโจมตี
     * ถึงแม้ HP จะไม่ลดลงก็ตาม
     */
    @Override
    public void takeDamage(double amount) {
        super.takeDamage(amount);
        guarding = false;
    }
}
