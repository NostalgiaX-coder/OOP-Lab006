public class Lab05 {

    /**
     * ทดสอบการทำงานของตัวละครและอุปกรณ์แต่ละชนิด
     * @param args ข้อมูลจาก command line ซึ่งไม่ได้ใช้ในโปรแกรมนี้
     * effects: แสดงผลการทดสอบการโจมตี การใช้ความสามารถพิเศษ
     * การสวมใส่และถอดอุปกรณ์ผ่านทาง Console
     */
    public static void main(String[] args) {
        Knight knight = new KnightCharacter("Knight");
        Wizard wizard = new WizardCharacter("Wizard");
        Assassin assassin = new AssassinCharacter("Assassin");
        Accessory amulet = new IronAmulet();
        Accessory gloves = new LeatherGloves();

        // ทดสอบการสวมใส่อุปกรณ์และการใส่อุปกรณ์ซ้ำ
        knight.equip(amulet);
        knight.equip(amulet);
        assassin.equip(gloves);
        System.out.println("Knight max HP after equipping the same amulet twice: " + knight.getMaxHP());
        System.out.println("Assassin attack with gloves: " + assassin.getAttackPower());

        // ทดสอบความสามารถป้องกันของ Knight
        knight.specialAbility();
        System.out.println("Knight defense while guarding: " + knight.getDefense());
        assassin.attack(knight);
        System.out.println("Knight HP after guarded attack: " + knight.getCurrentHP());
        assassin.attack(knight);
        System.out.println("Knight HP after another attack: " + knight.getCurrentHP());

        // ทดสอบการหลบหลีกของ Assassin
        assassin.specialAbility();
        knight.specialAttack(assassin);
        System.out.println("Assassin HP after dodge: " + assassin.getCurrentHP());
        knight.specialAttack(assassin);
        System.out.println("Assassin HP after Knight special attack: " + assassin.getCurrentHP());

        // ทดสอบการโจมตีพิเศษของ Wizard และกรณี Mana ไม่พอ
        wizard.specialAttack(knight);
        wizard.specialAttack(knight);
        System.out.println("Knight HP after two spells: " + knight.getCurrentHP());
        wizard.specialAttack(knight);
        System.out.println("Knight HP after spell attempt with " + wizard.getMana()
                + " mana: " + knight.getCurrentHP());

        // ทดสอบการฟื้นฟู Mana ไม่ให้เกินค่าสูงสุด
        wizard.specialAbility();
        System.out.println("Wizard mana after recovery: " + wizard.getMana());
        wizard.specialAbility();
        System.out.println("Wizard mana after another recovery: " + wizard.getMana()
                + "/" + wizard.getMaxMana());

        // ทดสอบการโจมตีพิเศษของ Assassin
        assassin.specialAttack(wizard);
        System.out.println("Wizard HP after Assassin special attack: " + wizard.getCurrentHP());
        assassin.specialAttack(wizard);
        System.out.println("Wizard HP after another special attack: " + wizard.getCurrentHP());

        // ทดสอบการถอดอุปกรณ์และการถอดอุปกรณ์ซ้ำ
        knight.unequip(amulet);
        knight.unequip(amulet);
        assassin.unequip(gloves);
        System.out.println("Knight max HP after removing the same amulet twice: " + knight.getMaxHP());
        System.out.println("Assassin attack after removing gloves: " + assassin.getAttackPower());
    }
}
