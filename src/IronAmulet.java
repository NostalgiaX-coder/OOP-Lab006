public class IronAmulet implements Amulet{
    /**
     * @return ชื่อของอุปกรณ์ Iron Amulet
     */
    @Override
    public String getName(){
        return "Iron Amulet";
    }
    /**
     * @return น้ำหนักของอุปกรณ์ มีค่าเท่ากับ 2
     */
    @Override
    public double getWeight(){
        return 2;
    }
    /**
     * @return โบนัสพลังป้องกัน 5 หน่วย
     */
    @Override
    public double getDefenseBonus(){
        return 5;
    }
    /**
     * @return โบนัสพลังชีวิตสูงสุด 20 หน่วย
     */
    @Override
    public double getHealthBonus(){
        return 20;
    }
}
