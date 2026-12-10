public class KnightCharacter extends BaseCharacter implements Knight {
    private boolean guarding;

    public KnightCharacter(String name) {
        super(name, 120, 20, 10, 5);
    }

    @Override
    public void specialAttack(Character target) {
        target.takeDamage(getAttackPower() * 2);
    }

    @Override
    public void specialAbility() {
        guarding = true;
    }

    @Override
    public double getDefense() {
        return guarding ? super.getDefense() * 1.5 : super.getDefense();
    }

    @Override
    public void takeDamage(double amount) {
        super.takeDamage(amount);
        guarding = false;
    }
}
