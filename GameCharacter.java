/**
 * GameCharacter.java - Represents one yerba mate drink, containing all data from Tea and 
 * number of passes (represents the number of people that have drank from the same gourd 
 * when sharing a mate in the traditional customs.) FIXME
 * 
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1.0
 */

/**
* UML CLASS DIAGRAM:
* 
* -------------------------------------------------------
* GameCharacter
* -------------------------------------------------------
* - name : String
* - class : String
* - alignment : String
* - gold : int
* - expPoints : int
* - hitPoints: int
* - armorClass : int
* - weapon1 : Weapon
* - weapon2 : Weapon
* -------------------------------------------------------
* + GameCharacter()
* + GameCharacter(name : String, characterClass : String, alignment : String, gold : int, expPoints : int, hitPoints : int, armorClass : int, weapon1 : Wepaon, weapon2 : Weapon)
* + GameCharacter(GameCharacter)
* + setName(name : String) : boolean
* + setCharacterClass(class : String) : boolean
* + setAlignment(alignment : String) : boolean
* + setGold(gold : int) : boolean
* + setExpPoints(expPoints : int) : boolean
* + setHitPoints(hitPoints : int) : boolean
* + setArmorClass(armorClass : int) : boolean
* + setWeapon1(weapon1 : Weapon) : boolean
* + setWeapon2(weapon2 : Weapon) : boolean
* + setAll(name : String, characterClass : String, alignment : String, gold : int, expPoints : int, hitPoints : int, armorClass : int, weapon1 : Wepaon, weapon2 : Weapon) : boolean
* + getName() : String
* + getCharacterClass() : String
* + getAlignment() : String
* + getGold() : int
* + getExpPoints() : int
* + getHitPoints() : int
* + getArmorClass() : int
* + getWeapon1() : Weapon
* + getWeapon2() : Weapon
* + toString() : String
* + equals(other : Object) : boolean
* + assist(GameCharacter) : void
* + attack(GameCharacter) : boolean
* -------------------------------------------------------
*/

public class GameCharacter {
    /********** CONSTANTS *********/
    public static final String DEFAULT_NAME = "Unnamed Adventurer";
    public static final String DEFAULT_CHARACTER_CLASS = "Commoner";
    public static final String DEFAULT_ALIGNMENT = "Neutral";
    public static final int DEFAULT_GOLD = 0;
    public static final int DEFAULT_EXP_POINTS = 0;
    public static final int DEFAULT_HIT_POINTS = 10;
    public static final int DEFAULT_ARMOR_CLASS = 10;

    /********** INSTANCE VARIABLES **********/
    private String name;
    private String characterClass;
    private String alignment;
    private int gold;
    private int expPoints;
    private int hitPoints;
    private int armorClass;
    private Weapon weapon1;
    private Weapon weapon2;

    /********** CONSTRUCTORS **********/
    /**
     * Default constructor using constant variable default values
     */
    public GameCharacter() {
        //Next two lines are for derived classes, DELETE LATER
        //super(); //step 1: set old data
        //this.setNumPasses(DEFAULT_NUM_PASSES); //step 2: set new data
        this(DEFAULT_NAME, DEFAULT_CHARACTER_CLASS, DEFAULT_ALIGNMENT, DEFAULT_GOLD, DEFAULT_EXP_POINTS, DEFAULT_HIT_POINTS, DEFAULT_ARMOR_CLASS);

    }

    /**
     * Full constructor with error handling (shuts down on invalid data)
     * 
     * @param name 
     */
    public GameCharacter(String name, String characterClass, String alignment, 
                         int gold, int expPotints, int hitPoints, int armorClases, 
                         Weapon weapon1, Weapon weapon2) {
        /*super(name, ounces, price, brewTemp); //step 1: set old data
        if (!this.setNumPasses(numPasses)) { //step 2: set new data
            System.out.println("ERROR: Bad data given to full YerbaMate constructor");
            System.exit(0);
        }*/

        if (!this.setAll(name, characterClass, alignment, gold, hitPoints, hitPoints, armorClases, weapon1, weapon2)) {
            System.out.println("ERROR: Bad data given to full GameCharacter constructor");
            System.exit(0);
        }
        


    }

    /**
     * Copy constructor creates deep copy of all instance variables
     */
    public GameCharacter(GameCharacter original) {
        if (original != null) {
            this.setAll(original.name, original.characterClass, original.alignment, original.gold,
                    original.expPoints, original.hitPoints, original.armorClass,
                    original.weapon1, original.weapon2);
        } else {
            System.out.println("ERROR: null data given to copy GameCharacter constructor");
            System.exit(0);
        }
    }

    /********** SETTERS / MUTATORS **********/

    public boolean setName(String name) {
        //TODO
    }

    public boolean setCharacterClass(String characterClass) {
        //TODO
    }

    public boolean setAlignment(String alignment) {
        //TODO
    }

    public boolean setGold(int gold) {
        //TODO
    }

    public boolean setExpPoints(int expPoints) {
        //TODO
    }

    public boolean setHitPoints(int hitPoints) {
        //TODO
    }

    public boolean setArmorClass(int armorClass) {
        //TODO
    }

    public boolean setWeapon1(Weapon weapon1) {
        if (weapon1 == null) {
            return false;
        } else {
            this.weapon1 = new Weapon(weapon1);
            return true;
        }
    }

    public boolean setWeapon2(Weapon weapon2) {
        if (weapon2 == null) {
            return false;
        } else {
            this.weapon2 = new Weapon(weapon2);
            return true;
        }
    }

    /**
     * Sets all valid instance variables
     * 
     * @param name
     * @param characterClass
     * @param alignment
     * @param gold
     * @param expPoints
     * @param hitPoints
     * @param armorClass
     * @param weapon1
     * @param weapon2
     * 
     * @return boolean true if all nine parameters are valid
     */
    public boolean setAll(String name, String characterClass, String alignment, 
                          int gold, int expPoints, int hitPoints, int armorClass, 
                          Weapon weapon1, Weapon weapon2) {
        return this.setName(name) && this.setClass(class) && this.setAlignment(alignment) &&
        this.setGold(gold) && this.setExpPoints(expPoints) && this.setHitPoints(hitPoints) &&
        this.setArmorClass(armorClass) && this.setWeapon1(weapon) && this.setWeapon2(weapon);
        
    }

    /********** GETTERS / ACCESSOR METHODS **********/

    public String getName() {
        return this.name;
    }

    public String getCharacterClass() {
        return this.characterClass;
    }

    public String getAlignment() {
        return this.alignment;
    }

    public int getGold() {
        return this.gold;
    }

    public int getExpPoints() {
        return this.expPoints;
    }

    public int getHitPoints() {
        return this.hitPoints;
    }

    public int getArmorClass() {
        return this.armorClass;
    }

    public Weapon getWeapon1() {
        return new Weapon(this.weapon1);
    }

    public Weapon getWeapon1() {
        return new Weapon(this.weapon1);

    /********** OTHER REQUIRED METHODS **********/
    /**
      * String of all instance variables
      * 
      * @return formatted String with date and description
      */
    @Override
    public String toString() {
        return String.format(
                "GameCharacter: %s, %s, %s, %d gold, %d exp points, %d hit points, %d armor class, Weapon 1: %s, Weapon 2: %s",
                this.name, this.characterClass, this.alignment, this.gold, this.expPoints,
                this.hitPoints, this.armorClass, this.weapon1, this.weapon2);
    }

    public boolean equals(Object other) {
        //TODO
    }

    /********** HELPER METHODS **********/

}