/**
 * Weapon.java - Represents one yerba mate drink, containing all data from Tea and 
 * number of passes (represents the number of people that have drank from the same gourd 
 * when sharing a mate in the traditional customs.)
 * 
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1.0
 */

/**
* UML CLASS DIAGRAM:
* 
* -------------------------------------------------------
* Weapon FIXME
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
    

    /********** INSTANCE VARIABLES **********/
    private String name;
    private int damage;
    private int range;
    private int attackBonus;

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
     * @param name 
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

    public boolean setName(String name) {
        //TODO
    }

    public boolean setDamage(int damage) {
        //TODO
    }

    public boolean setRange(int range) {
        //TODO
    }

    public boolean setAttackBonus(int attackBonus) {
        //TODO
    }

    /**
     * Sets all valid instance variables
     * 
     * @param 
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
        return String.format("%s (Damage: %d, Range: %d, Attack Bonus: %d)", this.name, this.damage, this.range, this.attackBonus);
    }

    public boolean equals(Object other) {
        //TODO
    }

    /********** HELPER METHODS **********/

}