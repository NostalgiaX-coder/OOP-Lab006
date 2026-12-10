public class LeatherGloves implements Gloves{
    /**
     * @return ชื่อของอุปกรณ์ Leather Gloves
     */
    @Override
    public String getName(){
        return "Leather Gloves";
    }
    /**
     * @return น้ำหนักของอุปกรณ์ มีค่าเท่ากับ 1
     */
    @Override
    public double getWeight(){
        return 1;
    }
    /**
     * @return โบนัสพลังโจมตี 3 หน่วย
     */
    @Override
    public double getAttackBonus(){
        return 3;
    }
    /**
     * @return โบนัสความเร็ว 2 หน่วย
     */
    @Override
    public double getSpeedBonus(){
        return 2;
    }
}
