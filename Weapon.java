/**
 * Weapon.java - Weapon class representing a weapon in a D&D style game
 * 
 * Class Invariant:
 * - name must be present (not null or length of 0)
 * - weapon stats >= 0
 * 
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1.0
 */

/**
* UML CLASS DIAGRAM:
* 
* -------------------------------------------------------
* Weapon
* -------------------------------------------------------
* - name : String
* - damage : int
* - range : int
* - attackBonus : int
* -------------------------------------------------------
* + Weapon()
* + Weapon(name : String, damage : int, range : int, attackBonus : int)
* + Weapon(Weapon)
* + setName(name : String) : boolean
* + setDamage(damage : int) : boolean
* + setRange(range : int) : boolean
* + setAttackBonus(attackBonus : int) : boolean
* + setAll(name : String, damage : int, range : int, attackBonus : int) : boolean
* + getName() : String
* + getDamage() : int
* + getRange() : int
* + getAttackBonus() : int
* + toString() : String
* + equals(other : Object) : boolean
* -------------------------------------------------------
*/

public class Weapon {
    /********** CONSTANTS *********/
    public static final String DEFAULT_NAME = "Unnamed Weapon";
    public static final int DEFAULT_DAMAGE = 3;
    public static final int DEFAULT_RANGE = 1;
    public static final int DEFAULT_ATTACK_BONUS = 0;

    //Remember we can also shorten it to: public static final int DEFAULT_DAMAGE = 3, DEFAULT_RANGE = 1, DEFAULT_ATTACK_BONUS = 0;
    

    /********** INSTANCE VARIABLES **********/
    private String name;
    private int damage;
    private int range;
    private int attackBonus;

    //We can also shorten it to: private int damage, range, attackBonus;

    /********** CONSTRUCTORS **********/
    /**
     * Default constructor using constant variable default values
     */
    public Weapon() {
        this(DEFAULT_NAME, DEFAULT_DAMAGE, DEFAULT_RANGE, DEFAULT_ATTACK_BONUS);
    }

    /**
     * Full constructor with error handling (shuts down on invalid data)
     * 
     * @param name          name of the weapon
     * @param damage        the amount of damage the weapon inflicts
     * @param range         the effective range of the weapon (in game units)
     * @param attackBonus   bonus added to attack rolls with this weapon
     */
    public Weapon(String name, int damage, int range, int attackBonus) {
        if (!this.setAll(name, damage, range, attackBonus)) {
            System.out.println("ERROR: Bad data given to full Weapon constructor");
            System.exit(0);
        }
    }

    /**
     * Copy constructor creates deep copy of all instance variables
     */
    public Weapon(Weapon original) {
        if (original != null) {
            this.setAll(original.name, original.damage, original.range, original.attackBonus);
        } else {
            System.out.println("ERROR: null data given to copy Weapon constructor");
            System.exit(0);
        }
    }

    /********** SETTERS / MUTATORS **********/
    /**
     * Set name for weapon object with error checking
     * 
     * @param name name of the weapon
     * @return boolean if a valid String (not null and not empty), false otherwise
     */
    public boolean setName(String name) {
        if (name != null && name.length() != 0) { //"Good data means it's not null and the length is greater than 0"
            this.name = name;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Sets damage amount that the weapon inflicts with error checking
     * 
     * @param damage the amount of damage the weapon inflicts
     * @return boolean true if valid (>=0), false otherwise
     */
    public boolean setDamage(int damage) {
        if (damage >= 0) {
            this.damage = damage;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Sets the range that the weapon can effectively hit a target with error checking
     * 
     * @param range the effective range of the weapon (in game units)
     * @return boolean true if valid (>=0), false otherwise
     */
    public boolean setRange(int range) {
        if (range >= 0) {
            this.range = range;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Sets the attack bonus amount that is added to attack rolls with this weapon with error checking
     * 
     * @param attackBonus bonus added to attack rolls with this weapon
     * @return boolean true if valid (>=0), false otherwise
     */
    public boolean setAttackBonus(int attackBonus) {
        if (attackBonus >= 0) {
            this.attackBonus = attackBonus;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Sets all valid instance variables
     * 
     * @param name          name of the weapon
     * @param damage        the amount of damage the weapon inflicts
     * @param range         the effective range of the weapon (in game units)
     * @param attackBonus   bonus added to attack rolls with this weapon
     * 
     * @return boolean true if all four parameters are valid
     */
    public boolean setAll(String name, int damage, int range, int attackBonus) {
        return this.setName(name) && this.setDamage(damage) && this.setRange(range) && this.setAttackBonus(attackBonus);
    
    }

    /********** GETTERS / ACCESSOR METHODS **********/

    public String getName() {
        return this.name;
    }

    public int getDamage() {
        return this.damage;
    }

    public int getRange() {
        return this.range;
    }

    public int getAttackBonus() {
        return this.attackBonus;
    }
    /********** OTHER REQUIRED METHODS **********/
    /**
      * String of all instance variables
      * 
      * @return formatted String with date and description
      */
    @Override
    public String toString() {
        return String.format("%s (Damage: %d, Range: %d, Attack Bonus: %d)",
                            this.name, this.damage, this.range, this.attackBonus);
    }

    public boolean equals(Object other) {
        if (other == null || other instanceof Weapon) { //"if the object doesn't exist or the types don't match then return false"
            return false;
        }
        Weapon otherWeapon = (Weapon) other; //We are downcasting safely here!
        return this.damage == otherWeapon.damage &&
               this.range == otherWeapon.range &&
               this.attackBonus == otherWeapon.attackBonus &&
               this.name.equals(otherWeapon.name);
    }

    /********** HELPER METHODS **********/

}