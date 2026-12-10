public interface Accessory{
    /**
     * @return ชื่อของอุปกรณ์
     */
    String getName();
    /**
     * @return น้ำหนักของอุปกรณ์
     */
    double getWeight();
    /**
     * @return โบนัสพลังป้องกัน ค่าเริ่มต้นคือ 0
     */
    default double getDefenseBonus(){
        return 0;
    }
    /**
     * @return โบนัสพลังชีวิตสูงสุด ค่าเริ่มต้นคือ 0
     */
    default double getHealthBonus(){
        return 0;
    }
    /**
     * @return โบนัสพลังโจมตี ค่าเริ่มต้นคือ 0
     */
    default double getAttackBonus(){
        return 0;
    }
    /**
     * @return โบนัสความเร็ว ค่าเริ่มต้นคือ 0
     */
    default double getSpeedBonus(){
        return 0;
    }
}
