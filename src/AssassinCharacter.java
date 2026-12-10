public class AssassinCharacter extends BaseCharacter implements Assassin {
    private boolean dodging;

    public AssassinCharacter(String name) {
        super(name, 90, 18, 5, 12);
    }

    @Override
    public void specialAttack(Character target) {
        target.takeDamage(getAttackPower() * 2.5);
    }

    @Override
    public void specialAbility() {
        dodging = true;
    }

    @Override
    public void takeDamage(double amount) {
        if (dodging) {
            dodging = false;
            return;
        }
        super.takeDamage(amount);
    }
}
