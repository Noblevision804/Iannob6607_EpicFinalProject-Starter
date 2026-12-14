/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class Attack { 

    /**
     * Creates a player with a name and default starting values.
     *
     * @param name the player's name
     */
    double damage = 0;
    public void attack() {
        System.out.println(Game.player.getName() + " deals " + damage + " damage!");
    }

    public static void dealAttackWithFirstWeapon()
    {
        for (int i = 0; i < Game.invetory.size(); i ++)
        {
            if (Game.invetory.get(i).weaponBehaivour != null)
            {
                Game.invetory.get(i).weaponBehaivour.attack();
                break;
            }
        }
        System.out.println("You curently have no weapons!");
    }
}
