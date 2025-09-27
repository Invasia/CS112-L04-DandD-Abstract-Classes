/**
 * Elf.java - Represents a character in a D&D style game
 * 
 * Class Invariants:
 * - all int values must be >= 0
 * - name must be present (not null or length of 0)
 * - class/alignment have to be part of allowed values (limited to classes from players handbook)
 * - weapon1 must exist, weapon2 can be null (means if we try to interact with weapon2 it might be null)
 * 
 * @author Nery Chapeton-Lamas <nery@miracosta.edu>
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1.0
 */

/**
* UML CLASS DIAGRAM:
* 
* -------------------------------------------------------
* Elf
* -------------------------------------------------------
* 
* -------------------------------------------------------
* + Elf()
* + Elf(name : String, classType : String, alignment : String, gold : int, expPoints : int, hitPoints : int, armorClass : int, weapon1 : Weapon, weapon2 : Weapon)
* + Elf(Elf)
* + setAll(name : String, classType : String, alignment : String, gold : int, expPoints : int, hitPoints : int, armorClass : int, weapon1 : Weapon, weapon2 : Weapon) : boolean
* + assist(GameCharacter) : void {abstract}
* + attack(GameCharacter) : boolean {abstract}
* -------------------------------------------------------
*/

public class Elf extends GameCharacter {
    /********** CONSTANTS *********/
    public static final String DEFAULT_NAME = "Unnamed Elf";
    public static final String DEFAULT_CLASS_TYPE = "Druid";
    public static final String DEFAULT_ALIGNMENT = "Lawful Neutral";
    public static final int DEFAULT_GOLD = 3000;
    public static final int DEFAULT_EXP_POINTS = 0;
    public static final int DEFAULT_HIT_POINTS = 125;
    public static final int DEFAULT_ARMOR_CLASS = 10;
    public static final Weapon DEFAULT_WEAPON_1 = new Weapon("The Spoon of Destiny", 75, 10, 7); //Use mushroom mallet in Dwarf tester weapon
    public static final Weapon DEFAULT_WEAPON_2 = new Weapon();

    //recall we are not overriding these variables, we are shadowing

    /********** INSTANCE VARIABLES **********/

    /********** CONSTRUCTORS **********/
    /**
     * Default constructor using constant variable default values
     */
    public Elf() {
        this(Elf.DEFAULT_NAME, Elf.DEFAULT_CLASS_TYPE, Elf.DEFAULT_ALIGNMENT, Elf.DEFAULT_GOLD,
             Elf.DEFAULT_EXP_POINTS, Elf.DEFAULT_HIT_POINTS, Elf.DEFAULT_ARMOR_CLASS, Elf.DEFAULT_WEAPON_1, Elf.DEFAULT_WEAPON_2);
             //it's not necessary, but it's good convention to still explicitly type Elf.CONSTANT_VARIABLE
    }

    /**
     * Full constructor with error handling (shuts down on invalid data)
     * 
     * @param name
     * @param classType
     * @param alignment
     * @param gold
     * @param expPoints
     * @param hitPoints
     * @param armorClass
     * @param weapon1
     * @param weapon2
     */
    public Elf(String name, String classType, String alignment, int gold, int expPoints, int hitPoints, int armorClass, 
               Weapon weapon1, Weapon weapon2) {
        super(name, classType, alignment, gold, expPoints, hitPoints, armorClass, weapon1, weapon2);
        
    }

    /**
     * Copy constructor creates deep copy of all instance variables
     */
    public Elf(Elf original) {
        super(original);
    }

    /********** SETTERS / MUTATORS **********/
    //No usual setters!


    /********** GETTERS / ACCESSOR METHODS **********/
    //No usual getters!


    /********** OTHER REQUIRED METHODS **********/
    //No equals() or toString()!


    /********** HELPER METHODS **********/
    /**
     * If param is Elf then heal, otherwise give some gold
     * 
     * @param other GameCharacter to help, will modify original object (HP or gold)
     * 
     */
    @Override
    public void assist(GameCharacter other) { //when we pass the object we're letting compiler know we will change the data
        if (other instanceof Elf) { //we made this instanceof instead of getClass to make it flexible for Elves and their descendants
            int healed = other.getHitPoints() + 10; //we're adding 10 hitpoints to the other character IF they're an elf
            other.setHitPoints(healed); //sets total HP, DOES NOT add on
            System.out.println("Assisted by healing 10");
            /*
             * Could also have potentially looked like this:
             * - other.heal(10);
             * - other.addHitPoints(10);
             */
        } else {
            int goldUpdated = (other.getGold()) + 5;
            other.setGold(goldUpdated);
            System.out.println("Assisted by giving 5 gold");
        }
    }

    /**
     * If param is Elf then more likely to hit but less damage, else less likely to hit but more damage
     * 
     * @param other GameCharacter to attack, will modify original object HP only
     * @param boolean indicating if attack was successful (could change this to int for more info)
     * 
     */
    @Override
    public boolean attack(GameCharacter other) {
        int diceRoll = (int)(Math.random() * 20) + 1; //Math.random normally calculates from 0.0 to 1.0, +1 bc the max would have been 19

        //calculate base damage
        int attackDamage = this.getExpPoints() / other.getArmorClass();
        int updateHitPoints = other.getHitPoints();

        //modify damage based on character type
        if (other instanceof Elf) {
            attackDamage /= 2;
            diceRoll += 5; //makes it so that it is more likely to hit
        }

        //if ever damage, make sure the HP doesn't go below 0
        if (attackDamage > updateHitPoints) {
            attackDamage = updateHitPoints; //by making them the same, means when we subtract AP from HP, we get 0
        }

        //determine if hit successful, it so update HP appropriately
        if (diceRoll > 10) {
            updateHitPoints -= attackDamage;
            other.setHitPoints(updateHitPoints);
            return true;
        } else {
            return false;
        }
        
    }

}