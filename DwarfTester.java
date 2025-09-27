public class DwarfTester {
    public static void main(String[] args) {

        /******* assist() TEST *******/

        //Dwarf assisting Dwarf
        /*Dwarf healer = new Dwarf();
        Dwarf wounded = new Dwarf();
        wounded.setHitPoints(100);
        System.out.println("Before assist:" + wounded.getHitPoints());
        healer.assist(wounded);
        System.out.println("After assist (Dwarf->Dwarf):" + wounded.getHitPoints());*/

        //Dwarf assisting Elf
        /*Dwarf generousDwarf = new Dwarf()
        Elf poorElf = new Elf();
        poorDwarf.setGold(0);
        System.out.println("Before assist:" + poorElf.getGold());
        generousElf.assist(poorDwarf);
        System.out.println("After assist (Dwarf->Elf):" + poorElf.getGold());*/

        /******* attack() TEST *******/
        //System.out.println();

        //Dwarf attacking Dwarf
        /*Dwarf attacker = new Dwarf();
        Dwarf defender = new Dwarf();
        attacker.setExpPoints(40);
        defender.setArmorClass(10);
        defender.setHitPoints(20);
        System.out.println("Before attack: " + defender.getHitPoints());
        boolean hit = attacker.attack(defender);
        System.out.println("Attack hit? " + hit);
        System.out.println("After attack (Dwarf->Dwarf): " + defender.getHitPoints());*/

        //Dwarf attacking Elf
        /*Dwarf attacker = new Dwarf();
        Elf defender = new Elf();
        attacker.setExpPoints(40);
        defender.setArmorClass(10);
        defender.setHitPoints(20);
        System.out.println("Before attack: " + defender.getHitPoints());
        boolean hit = attacker.attack(defender);
        System.out.println("Attack hit? " + hit);
        System.out.println("After attack (Dwarf->Elf): " + defender.getHitPoints());*/

    }
}
