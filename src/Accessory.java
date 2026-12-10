public interface Accessory{
    String getName();
    double getWeight();

    default double getDefenseBonus(){
        return 0;
    }
    default double getHealthBonus(){
        return 0;
    }
    default double getAttackBonus(){
        return 0;
    }
    default double getSpeedBonus(){
        return 0;
    }
}