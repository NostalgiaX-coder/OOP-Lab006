public class WizardCharacter extends BaseCharacter implements Wizard {
    private final double maxMana = 50;
    private double mana = maxMana;

    public WizardCharacter(String name) {
        super(name, 80, 15, 4, 7);
    }

    @Override
    public double getMana() {
        return mana;
    }

    @Override
    public double getMaxMana() {
        return maxMana;
    }

    @Override
    public void specialAttack(Character target) {
        if (mana < 20) {
            return;
        }
        mana -= 20;
        target.takeDamage(getAttackPower() * 3);
    }

    @Override
    public void specialAbility() {
        mana = Math.min(mana + 30, maxMana);
    }
}
