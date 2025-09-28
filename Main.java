import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        /******* DECLARATION / INITIALIZATION *******/
        //Normally we'd have code here for user input
        /*GameCharacter player1 = new Elf("Crab Bisque", "Rogue", "Lawful Evil", 5000, 700, 100, 6,
                new Weapon("Conniver's Kunai", 50, 10, 300), null);
        GameCharacter player2 = new Elf("New Zealand Kiwi", "Ranger", "Chaotic Neutral", 3000, 1000, 125, 5,
                new Weapon("Sydney Sleeper", 50, 200, 150), Elf.DEFAULT_WEAPON_1);*/

        GameCharacter player1 = new Dwarf("Panini Cupcake", "Fighter", "Chaotic Evil", 20000, 700, 250, 6,
                new Weapon("Market Gardener", 120, 10, 100), null);
        GameCharacter player2 = new Dwarf("Pootis Spencer", "Barbarian", "Chaotic Neutral", 15000, 1000, 300, 10,
                new Weapon("Ham Shank", 90, 15, 15), Dwarf.DEFAULT_WEAPON_1);

        boolean battleDone = false;
        GameCharacter winner = null, loser = null, offense, defense, temp;
        int menuChoice;

        System.out.println("\nFlipping coin...");
        int simulateFlip = (int) (Math.random() * 2); //0 or 1 value
        if (simulateFlip == 0) { //heads
            System.out.println("...Heads!");
            offense = player1; //we are shallow copying, no need of deep copying; storing references to these objects
            defense = player2;
        } else {
            System.out.println("...Tails!");
            offense = player2;
            defense = player1;
        }
        System.out.println(offense.getName() + "...your first!\n");

        /******* INPUT / PROCESSING / OUTPUT *******/
        do {
            Main.printSidebySide(offense, defense);
            System.out.println();
            //print menu + input choice
            System.out.println(offense.getName() + ", what would you like to do?\n");
            System.out.println("1) Attack");
            System.out.println("2) Assist (Attempt to befriend)");
            System.out.println("2) Run Away!");
            System.out.println("Enter choice> ");
            menuChoice = keyboard.nextInt();
            System.out.println();

            switch (menuChoice) {
                case 1:
                    battleDone = Main.attackChoice(offense, defense);
                    if (battleDone) {
                        winner = offense;
                        loser = defense;
                        System.out.println("\n" + winner.getName() + " has KO'd " + loser.getName() + "!"); //batleDone will become true once opponent is knocked out
                    }
                    break;
                case 2:
                    Main.assistChoice(offense, defense);
                    System.out.println(offense.getName() + " assisted " + defense.getName() + "!");
                    break;
                case 3:
                    System.out.println(offense.getName() + " ran away! Why? We may never know...");
                    battleDone = true;
                    winner = defense;
                    loser = offense;
                    break;
                default:
                    System.out.println("\nERROR: please try again and enter valid choice of 1-3");
                    break;
            }

            //switch for next round
            System.out.println();
            temp = offense; //the reason our variables being switched off like this is because Java can only do one things at a time
            offense = defense;
            defense = temp;
        } while (!battleDone); //all above is done while the battle is not done!
        //when battle is done, below shown will be printed

        keyboard.close();

        System.out.println("\n!!! " + winner.getName() + " beat " + loser.getName() + " !!!\n\n");

        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║                FINAL STATS                 ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("Winner\n" + winner.toAscii() + "\n");
        System.out.println("Loser\n" + winner.toAscii() + "\n");

        System.out.println("Thank you for playing!");
    }
    
    public static void assistChoice(GameCharacter assister, GameCharacter reciever) {
        assister.assist(reciever);
    }

    //@return true if defender is defeated, false is still has HP left
    public static boolean attackChoice(GameCharacter attacker, GameCharacter defender) {
        boolean successfulAttack = attacker.attack(defender); //polymorphism at the last minute will determine if we're an elf or dward and which attack method to use

        if (successfulAttack) {
            System.out.println("It was a hit! " + defender.getName() + " took some damage...");
        } else {
            System.out.println("It was a misss :( " + defender.getName() + " took no damage...");
        }

        return defender.getHitPoints() == 0;
    }

    public static void printSidebySide(GameCharacter left, GameCharacter right) {
        String[] leftParts = left.toAscii().split("\n");
        String[] rightParts = right.toAscii().split("\n");

        for (int i = 0; i < leftParts.length; i++) {
            System.out.print(leftParts[i]);

            if (i == leftParts.length / 2) { //"if it's in the middle spot"
                System.out.print("-->");
            } else {
                System.out.print("   ");
            }

            System.out.println(rightParts[i]);
        }
    }
}