public class ElfTester {
    public static void main(String[] args) {

        /******* assist() TEST *******/

        //Elf healing Elf
        /*Elf healer = new Elf();
        Elf wounded = new Elf();
        wounded.setHitPoints(100);
        System.out.println("Before assist:" + wounded.getHitPoints());
        healer.assist(wounded);
        System.out.println("After assist (Elf->Elf):" + wounded.getHitPoints());*/

        //Elf healing Dwarf
        /*Elf generousElf = new Elf()
        Dwarf poorDwarf = new Dwarf();
        poorDwarf.setGold(0);
        System.out.println("Before assist:" + poorDwarf.getGold());
        generousElf.assist(poorDwarf);
        System.out.println("After assist (Elf->Dwarf):" + poorDwarf.getGold());*/

        /******* attack() TEST *******/
        //System.out.println();

        //Elf attacking Elf
        /*Elf attacker = new Elf();
        Elf defender = new Elf();
        attacker.setExpPoints(40);
        defender.setArmorClass(10);
        defender.setHitPoints(20);
        System.out.println("Before attack: " + defender.getHitPoints());
        boolean hit = attacker.attack(defender);
        System.out.println("Attack hit? " + hit);
        System.out.println("After attack (Elf->Elf): " + defender.getHitPoints());*/

        //Elf attacking Dwarf
        /*Elf attacker = new Elf();
        Dwarf defender = new Dwarf();
        attacker.setExpPoints(40);
        defender.setArmorClass(10);
        defender.setHitPoints(20);
        System.out.println("Before attack: " + defender.getHitPoints());
        boolean hit = attacker.attack(defender);
        System.out.println("Attack hit? " + hit);
        System.out.println("After attack (Elf->Dwarf): " + defender.getHitPoints());*/

    }
}
