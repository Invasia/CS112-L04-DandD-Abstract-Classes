public class GameCharacterTester {
    public static void main(String[] args) {

        //Respectively comment or uncomment the // in other to run tests

        /***** toString() / Full Constructor TEST *****/
        // Always make sure you have toString(), full constructor (and default constructor), and setAll() implemented

        //The second we turn GameCharcter into an abstract class, this error will be thrown. We can build constructors in an abstract class but we cannot call them
        /*GameCharacter goodTest1 = new GameCharacter("Pootis Spencer", "Barbarian", "Chaotic Good", 20000, 1000, 300, 100,
                                                    new Weapon("Killer Boxing Gloves", 80, 10, 6), null);*/
        /*GameCharacter goodTest2 = new GameCharacter("Pootis Spencer", "baRbariAn", "Chaotic GOOd", 20000, 1000, 300, 100,
                                                    new Weapon("Killer Boxing Gloves", 80, 10, 6), null);*/
        /*GameCharacter badTest1 = new GameCharacter("Pootis Spencer", "Barbarian", "Chaotic Good", 20000, 1000, 300, -100,
                                                    new Weapon("Killer Boxing Gloves", 80, 10, 6), null);*/
        /*GameCharacter badTest2 = new GameCharacter("Pootis Spencer", "Barbarian", "Chaotic Good", 20000, 1000, 300, 100,
                                                    new Weapon(null, 80, 10, 6), null);*/
        /*GameCharacter badTest3 = new GameCharacter("Pootis Spencer", "Barbarian", "Chaotic Good", 20000, 1000, 300, 100,
                                                    null, null);*/

        //System.out.println(goodTest2);

        /******* Setters TEST *******/
        //GameCharacter hero = new GameCharacter();

        // Test with a valid name
        /*boolean goodName = hero.setName("Bobingus the Second");
        System.out.println("setName returned: " + goodName);
        System.out.println("After setName: " + hero);*/
        
        // Test with invalid name (empty String)
        /*boolean badName1 = hero.setName("");
        System.out.println("setName returned: " + badName1);
        System.out.println("After setName: " + hero);*/
        
        // Test with null
        /*boolean badName2 = hero.setName(null);
        System.out.println("setName returned: " + badName2);
        System.out.println("After setName: " + hero);*/
        
        // Test with valid gold value
        /*boolean validGold = hero.setGold(10);
        System.out.println("setGold returned: " + validGold);
        System.out.println("After setGold: " + hero);*/

        // Test with invalid gold value
        /*boolean invalidGold = hero.setGold(-4000);
        System.out.println("setGold returned: " + invalidGold);
        System.out.println("After setGold: " + hero);*/

        //remember, when testing setters they will not provide an error message unlike setAll(), toString(), and constructors

        /******* setAll() TEST *******/
        /*System.out.println("Before setAll: " + goodTest1);
        boolean result = goodTest1.setAll("Pootis Spencer", "baRbariAn", "Chaotic GOOd", 20000, 1000, 300, 100,
                                          new Weapon("Killer Boxing Gloves", 80, 10, 6), null);
        
        System.out.println("setAll returned: " + result);
        System.out.println("After setAll: " + goodTest1);*/
        
        
        /******* Default Constructor TEST *******/
        /*GameCharacter testResult = new GameCharacter();

        System.out.println(testResult);*/

    }
}
