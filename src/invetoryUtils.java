public class invetoryUtils {
    private static int MAXSTACK = 5;
     /**
     * Adds an item to the player's invetory
     */
    public static  void addItemToInvetory(String itemName, int amount)
    {
        int itemsToAddLeft = amount;
        if (Game.invetory.size() > 0)
        {
            for (int i = 0; i < Game.invetory.size(); i ++)
            {
                if (Game.invetory.get(i).name.equals(itemName))
                {
                    System.out.println("w");
                    if (Game.invetory.get(i).amount + itemsToAddLeft > MAXSTACK)
                    {
                        itemsToAddLeft = itemsToAddLeft - (MAXSTACK - Game.invetory.get(i).amount);
                        Game.item change = Game.invetory.get(i);
                        change.amount = MAXSTACK;
                        Game.invetory.set(i, change);
                        if (itemsToAddLeft <= 0)
                            break;
                    }
                    else
                    {
                        Game.item change = Game.invetory.get(i);
                        change.amount+= itemsToAddLeft;
                        Game.invetory.set(i, change);
                        itemsToAddLeft = 0;
                        break;
                    }
                }
            }
        }
        if (itemsToAddLeft == amount)
        {
            while (itemsToAddLeft > 0) {
                Game.item add = new Game.item();
                add.name = itemName;
                if (itemsToAddLeft > MAXSTACK)
                {
                    add.amount = MAXSTACK;
                    itemsToAddLeft = itemsToAddLeft - MAXSTACK;
                }
                else
                {
                    add.amount = itemsToAddLeft;
                    itemsToAddLeft = 0;
                }
                if (add.name == "Wooden sword")
                    add.weaponBehaivour = new W_wodenSword();
                if (add.name == "Stone sword")
                    add.weaponBehaivour = new W_stoneSword();
                Game.invetory.add(add);
            }
        }
    }
     /**
     * checks the player's invetory to remove items with negative amounts
     */
    public static  void refreshInvetory()
    {
        for (int i = 0; i < Game.invetory.size(); i ++)
        {
            if (Game.invetory.get(i).amount <= 0)
            {
                Game.invetory.remove(i);
                if (i - 1 >= 0 && Game.invetory.size() > 0)
                    i = i -1;
            }
        }
    }
}
