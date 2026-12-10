public class LeatherGloves implements Gloves{
    @Override
    public String getName(){
        return "Leather Gloves";
    }
    @Override
    public double getWeight(){
        return 1;
    }
    @Override
    public double getAttackBonus(){
        return 3;
    }
    @Override
    public double getSpeedBonus(){
        return 2;
    }
}
