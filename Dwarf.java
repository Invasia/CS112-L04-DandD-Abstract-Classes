/**
 * Dwarf.java - Represents a character in a D&D style game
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
* Dwarf
* -------------------------------------------------------
* 
* -------------------------------------------------------
* + Dwarf()
* + Dwarf(name : String, classType : String, alignment : String, gold : int, expPoints : int, hitPoints : int, armorClass : int, weapon1 : Weapon, weapon2 : Weapon)
* + Dwarf(Dwarf)
* + setAll(name : String, classType : String, alignment : String, gold : int, expPoints : int, hitPoints : int, armorClass : int, weapon1 : Weapon, weapon2 : Weapon) : boolean
* + assist(GameCharacter) : void {abstract}
* + attack(GameCharacter) : boolean {abstract}
* -------------------------------------------------------
*/

public class Dwarf extends GameCharacter {
    /********** CONSTANTS *********/
    public static final String DEFAULT_NAME = "Unnamed Dwarf";
    public static final String DEFAULT_CLASS_TYPE = "Fighter";
    public static final String DEFAULT_ALIGNMENT = "Chaotic Neutral";
    public static final int DEFAULT_GOLD = 5000;
    public static final int DEFAULT_EXP_POINTS = 0;
    public static final int DEFAULT_HIT_POINTS = 125;
    public static final int DEFAULT_ARMOR_CLASS = 10;
    public static final Weapon DEFAULT_WEAPON_1 = new Weapon("Toothpick of Terror", 50, 5, 1);
    public static final Weapon DEFAULT_WEAPON_2 = new Weapon();

    //recall we are not overriding these variables, we are shadowing

    /********** INSTANCE VARIABLES **********/

    /********** CONSTRUCTORS **********/
    /**
     * Default constructor using constant variable default values
     */
    public Dwarf() {
        this(Dwarf.DEFAULT_NAME, Dwarf.DEFAULT_CLASS_TYPE, Dwarf.DEFAULT_ALIGNMENT, Dwarf.DEFAULT_GOLD,
             Dwarf.DEFAULT_EXP_POINTS, Dwarf.DEFAULT_HIT_POINTS, Dwarf.DEFAULT_ARMOR_CLASS, Dwarf.DEFAULT_WEAPON_1, Dwarf.DEFAULT_WEAPON_2);
             //it's not necessary, but it's good convention to still explicitly type Dwarf.CONSTANT_VARIABLE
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
    public Dwarf(String name, String classType, String alignment, int gold, int expPoints, int hitPoints, int armorClass, 
               Weapon weapon1, Weapon weapon2) {
        super(name, classType, alignment, gold, expPoints, hitPoints, armorClass, weapon1, weapon2);
        
    }

    /**
     * Copy constructor creates deep copy of all instance variables
     */
    public Dwarf(Dwarf original) {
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
     * If param is Dwarf then increase armor, otherwise give some gold
     * 
     * @param other GameCharacter to help, will modify original object (armor class or gold)
     * 
     */
    @Override
    public void assist(GameCharacter other) { //when we pass the object we're letting compiler know we will change the data
        if (other instanceof Dwarf) { //we made this instanceof instead of getClass to make it flexible for Dwarves and their descendants
            int armoredUp = other.getArmorClass() + 5; //we're adding 10 hitpoints to the other character IF they're an elf
            other.setArmorClass(armoredUp); //sets total AC, DOES NOT add on
            System.out.println("Assisted by increasing armor class by 10");
        } else {
            int goldUpdated = (other.getGold()) + 5;
            other.setGold(goldUpdated);
            System.out.println("Assisted by giving 5 gold");
        }
    }

    /**
     * If param is Dwarf then damage calc ignores own armor class, else damage calc based on armor class
     * 
     * @param other GameCharacter to attack, will modify original object HP only
     * @param boolean indicating if attack was successful (could change this to int for more info)
     * 
     */
    @Override
    public boolean attack(GameCharacter other) {
        //initialize variables that will be useful regardless of which type is attacked
        int diceRoll = (int)(Math.random() * 20) + 1; //Math.random normally calculates from 0.0 to 1.0, +1 bc the max would have been 19
        int attackDamage;
        int updatedHitPoints = other.getHitPoints();

        //calculate damage based on character type
        if (other instanceof Dwarf) {
            attackDamage = this.getExpPoints() / other.getArmorClass(); //if I have high EXP and they have low AC, then I want to do big damage
                                                                        //if THEY have high AC and I have low EXP == I do very little damage
        } else { //if they're not a dward, we want to do more damage
            attackDamage = this.getExpPoints() * this.getArmorClass() / other.getArmorClass();
        }

        //if over damage, make sure HP doesn't go past 0
        if (attackDamage > updatedHitPoints) {
            attackDamage = updatedHitPoints; //will be subtracted if successful hit
        }

        //if hit successful, update hit points calculated
        if (diceRoll > 10) {
            updatedHitPoints = updatedHitPoints - attackDamage;
            other.setHitPoints(updatedHitPoints);
            //System.out.println("Attacked for " + attackDamage + " damage!"); //Test Output
            return true;
        } else {
            return false;
        }
        
    }

}