/**
 * GameCharacter.java - Represents a character in a D&D style game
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
* GameCharacter {abstract}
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
* + GameCharacter(name : String, classType : String, alignment : String, gold : int, expPoints : int, hitPoints : int, armorClass : int, weapon1 : Weapon, weapon2 : Weapon)
* + GameCharacter(GameCharacter)
* + setName(name : String) : boolean
* + setClassType(classType : String) : boolean
* + setAlignment(alignment : String) : boolean
* + setGold(gold : int) : boolean
* + setExpPoints(expPoints : int) : boolean
* + setHitPoints(hitPoints : int) : boolean
* + setArmorClass(armorClass : int) : boolean
* + setWeapon1(weapon1 : Weapon) : boolean
* + setWeapon2(weapon2 : Weapon) : boolean
* + setAll(name : String, classType : String, alignment : String, gold : int, expPoints : int, hitPoints : int, armorClass : int, weapon1 : Weapon, weapon2 : Weapon) : boolean
* + getName() : String
* + getClassType() : String
* + getAlignment() : String
* + getGold() : int
* + getExpPoints() : int
* + getHitPoints() : int
* + getArmorClass() : int
* + getWeapon1() : Weapon
* + getWeapon2() : Weapon
* + toString() : String
* + equals(other : Object) : boolean
* + assist(GameCharacter) : void {abstract}
* + attack(GameCharacter) : boolean {abstract}
* -------------------------------------------------------
*/


// Write code normally then make it abstract; create the concrete parts
public abstract class GameCharacter {
    /********** CONSTANTS *********/
    public static final String DEFAULT_NAME = "Unnamed Adventurer";
    public static final String DEFAULT_CLASS_TYPE = "Paladin";
    public static final String DEFAULT_ALIGNMENT = "Neutral";
    public static final int DEFAULT_GOLD = 100;
    public static final int DEFAULT_EXP_POINTS = 0;
    public static final int DEFAULT_HIT_POINTS = 200;
    public static final int DEFAULT_ARMOR_CLASS = 10;
    public static final Weapon DEFAULT_WEAPON_1 = new Weapon();
    public static final Weapon DEFAULT_WEAPON_2 = null;

    public static final String[] VALID_CLASSES = { "Barbarian", "Bard", "Cleric", "Druid", "Fighter", "Monk",
                                                   "Paladin", "Ranger", "Rogue", "Sorcerer", "Warlock", "Wizard"};
    public static final String[] VALID_ALIGNMENTS = { "Lawful Good", "Neutral Good", "Chaotic Good",
                                                      "Lawful Neutral", "Neutral", "Chaotic Neutral",
                                                      "Lawful Evil", "Neutral Evil", "Chaotic Evil"};

    /********** INSTANCE VARIABLES **********/
    private String name;
    private String classType;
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
        this(DEFAULT_NAME, DEFAULT_CLASS_TYPE, DEFAULT_ALIGNMENT, DEFAULT_GOLD,
             DEFAULT_EXP_POINTS, DEFAULT_HIT_POINTS, DEFAULT_ARMOR_CLASS, DEFAULT_WEAPON_1, DEFAULT_WEAPON_2);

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
     *  
     */
    public GameCharacter(String name, String classType, String alignment, 
                         int gold, int expPoints, int hitPoints, int armorClass, 
                         Weapon weapon1, Weapon weapon2) {

        if (!this.setAll(name, classType, alignment, gold, expPoints, hitPoints, armorClass, weapon1, weapon2)) {
            System.out.println("ERROR: Bad data given to full GameCharacter constructor");
            System.exit(0);
        }
        
    }

    /**
     * Copy constructor creates deep copy of all instance variables
     */
    public GameCharacter(GameCharacter original) {
        if (original != null) {
            this.setAll(original.name, original.classType, original.alignment, original.gold,
                        original.expPoints, original.hitPoints, original.armorClass,
                        original.weapon1, original.weapon2);
        } else {
            System.out.println("ERROR: null data given to copy GameCharacter constructor");
            System.exit(0);
        }
    }

    /********** SETTERS / MUTATORS **********/

    public boolean setName(String name) {
        if (name != null && name.length() > 0) { 
            this.name = name;
            return true;
        } else {
            return false;
        }
    }

    public boolean setClassType(String classType) {
        if (GameCharacter.isInArray(VALID_CLASSES, classType)) {
            this.classType = classType;
            return true;
        } else {
            return false;
        }
    }

    public boolean setAlignment(String alignment) {
        if (GameCharacter.isInArray(VALID_ALIGNMENTS, alignment)) {
            this.alignment = alignment;
            return true;
        } else {
            return false;
        }
    }

    public boolean setGold(int gold) {
        if (gold >= 0) {
            this.gold = gold;
            return true;
        } else {
            return false;
        }
    }

    public boolean setExpPoints(int expPoints) {
        if (expPoints >= 0) {
            this.expPoints = expPoints;
            return true;
        } else {
            return false;
        }
    }

    public boolean setHitPoints(int hitPoints) {
        if (hitPoints >= 0) {
            this.hitPoints = hitPoints;
            return true;
        } else {
            return false;
        }
    }

    public boolean setArmorClass(int armorClass) {
        if (armorClass >= 0) {
            this.armorClass = armorClass;
            return true;
        } else {
            return false;
        }
    }

    public boolean setWeapon1(Weapon weapon1) { //in the arguments, our instance variable is a class type so we must deep copy
        if (weapon1 != null) { //we said weapon1 cannot be null
            this.weapon1 = new Weapon(weapon1);
            return true;
        } else {
            return false;
        }
    }

    public boolean setWeapon2(Weapon weapon2) {
        if (weapon2 == null) {
            this.weapon2 = null;
        } else { //if it's not null then we deep copy bc that means there IS data
            this.weapon2 = new Weapon(weapon2);
        }
        return true;
    }

    /**
     * Sets all valid instance variables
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
     * 
     * @return boolean true if all nine parameters are valid
     */
    public boolean setAll(String name, String classType, String alignment, 
                          int gold, int expPoints, int hitPoints, int armorClass, 
                          Weapon weapon1, Weapon weapon2) {
        return this.setName(name) && this.setClassType(classType) && this.setAlignment(alignment) &&
        this.setGold(gold) && this.setExpPoints(expPoints) && this.setHitPoints(hitPoints) &&
        this.setArmorClass(armorClass) && this.setWeapon1(weapon1) && this.setWeapon2(weapon2);
        
    }

    /********** GETTERS / ACCESSOR METHODS **********/

    public String getName() {
        return this.name;
    }

    public String getClassType() {
        return this.classType;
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

    public Weapon getWeapon2() {
        if (this.weapon2 == null) {
            return null;
        } else {
            return new Weapon(this.weapon2);
        }
    }

    /********** OTHER REQUIRED METHODS **********/
    /**
      * String of all instance variables
      * 
      * @return formatted String with date and description
      */
    @Override
    public String toString() {
        String weapons = "Equipped = {" + this.weapon1 + "}";
        if (this.weapon2 != null) {
            weapons += "+ {" + this.weapon2 + "}";
        }
        return String.format(
                "GameCharacter: %s, %s, %s, %d gold, %d exp points, %d hit points, %d armor class%n\t%s",
                this.name, this.classType, this.alignment, this.gold, this.expPoints,
                this.hitPoints, this.armorClass, weapons);
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof GameCharacter)) { //checking if the object is null or not an instanceof character
            return false; //thus if it's not, the character doesn't exist, and it should return false
        }
        GameCharacter otherCharacter = (GameCharacter) other;
        boolean secondWeaponsEqual = (this.weapon2 == null && otherCharacter.weapon2 == null) ||
                                      this.weapon2.equals(otherCharacter.weapon2); //by typecasting here we are able to address the other object's weapons, name, gold, aligntment, etc.
        return this.name.equals(otherCharacter.name) && this.classType.equals(otherCharacter.classType) &&
               this.alignment.equals(otherCharacter.alignment) && this.gold == otherCharacter.gold &&
               this.expPoints == otherCharacter.expPoints && this.hitPoints == otherCharacter.hitPoints &&
               this.armorClass == otherCharacter.armorClass && this.weapon1.equals(otherCharacter.weapon1) &&
               secondWeaponsEqual;
    }

    /********** HELPER METHODS **********/
    //we make this method private because it has nothing to do with GameCharacter; potentially this could have been in a Utility.belt
    private static boolean isInArray(String[] values, String value) { //recall: this is static bc we don't have to create an object for it
        if (values == null || value == null) { //checking if array is null or if the string value is null
            return false; //if either one is null then there's nothing to do or check so we return false
        }

        //from this point, compiler knows our array exists; proceed below
        int location = 0;
        boolean isPresent = false; //false bc we haven't found it yet; barely started looking

        while (!isPresent && location < values.length) { //while not found & haven't reached the end of array
            isPresent = values[location].equalsIgnoreCase(value); //checking here if the location we're currently at which is 0, is it equal to the string value we're given
            location++;
        }
        return isPresent;
    }

    public String toAscii() {
        final String BAR = "────────────────────────────────────────",
            DIVIDER = "├" + BAR + "┤";
        final int BAR_LENGTH = BAR.length();

            String identity = this.name + " (" + this.getClass().getCanonicalName() + " / " + this.classType + ")";
            String hp = "HP: " + this.hitPoints,
                   xp = "XP: " + this.expPoints,
                   armor = "AC: " + this.armorClass, 
                   gold = String.format("%,dG", this.gold);
            int identityCenterWidth = (identity.length() + BAR_LENGTH) / 2;
            int alignmentCenterWidth = (this.alignment.length() + BAR_LENGTH) / 2;
            int specWidth = BAR.length() / 4;

            //top of box with name, race, class and alignment
            String ascii = "┌" + BAR + "┐\n";
            ascii += String.format("│%" + identityCenterWidth + "s%" + (BAR_LENGTH - identityCenterWidth) + "s│%n", identity, ""); //center identity in ascii box
            ascii += String.format("│%" + alignmentCenterWidth + "s%" + (BAR_LENGTH - alignmentCenterWidth) + "s│%n", this.alignment, ""); //center alignment in ascii box
            ascii += DIVIDER + "\n";

            //add on each of the stats on same row (note -2-1 bc of extra space added after)
            ascii += String.format("│ %-" + (specWidth-2) + "s", hp);
            ascii += String.format("│ %-" + (specWidth-2) + "s", xp);
            ascii += String.format("│ %-" + (specWidth-2) + "s", armor);
            ascii += String.format("│ %" + (specWidth-2) + "s │\n", gold);

            //bottom of box
            ascii += "└" + BAR + "┘";

            return ascii;
    }

    /********** ABSTRACT METHODS **********/
    //Remember, a class can be made abstract only if it has abstract methods
    //We tell compiler that whoever inherits these methods that (the derived classes) must create the method body for it
    public abstract void assist(GameCharacter other);
    public abstract boolean attack(GameCharacter other);


}