public class IronAmulet implements Amulet{
    @Override
    public String getName(){
        return "Iron Amulet";
    }
    @Override
    public double getWeight(){
        return 2;
    }
    @Override
    public double getDefenseBonus(){
        return 5;
    }
    @Override
    public double getHealthBonus(){
        return 20;
    }
}
