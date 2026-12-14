/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class W_stoneSword extends Attack { 

    /**
     * Creates a player with a name and default starting values.
     *
     * @param name the player's name
     */

    double damage = 15;
    public void attack() {
        System.out.println(Game.player.getName() + " deals " + damage + " melee damage!");
    }
    public void attack(double critChance) {
        if (Math.random() * 100 <= critChance)
        {
            System.out.println(Game.player.getName() + " deals a critical hit of" + (damage * 1.4) + " melee damage!");
        }
        else
        {
            System.out.println(Game.player.getName() + " deals " + damage + " melee damage!");
        }
    }
}
