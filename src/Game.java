import java.util.Scanner;

/**
 * Controls the main game flow and menu system.
 *
 * Student Notes:
 * - This class handles the main menu and user choices.
 * - You will expand this class throughout the project.
 * - Keep major game flow here, and move detailed logic into other classes later.
 */
public class Game {

    private Scanner input;
    private Player player;
    private boolean running;

    
    /**
     * Constructs the game and prepares required resources.
     */
    public Game() {
        input = new Scanner(System.in);
        running = true;
    }
    public Player getPlayer()
    {
        return player;
    }
    /**
     * Starts the game loop.
     */
    public void start() {
        Utils.printHeader("Welcome to the Java EPIC Final Project");
         while (running) {
            displayMenu();
            int choice = Utils.readInt(input, "Enter your choice: ");

            switch (choice) {
                case 1:
                    createPlayer();
                    break;
                case 2:
                    startMission();
                    break;
                case 3:
                    viewPlayer();
                    break;
                /*case 4:
                    String name = Utils.readNonEmptyString(input, "Enter item name: ");
                    int amount = Utils.readInt(input, "Enter item amount: ");
                    invetoryUtils.addItemToInvetory(new Item(name),amount);
                    break;*/
                case 4:
                    exitGame();
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid menu option.");
            }
        }
        input.close();
    }

    /**
     * Displays the main menu.
     */
    private void displayMenu() {
        System.out.println();
        System.out.println("========== MAIN MENU ==========");
        System.out.println("1. Create Player");
        System.out.println("2. Start Game Mission");
        System.out.println("3. View Player");
        System.out.println("4. Exit");
        System.out.println("================================");
    }

    /**
     * Creates a player if one does not already exist.
     */
    private void createPlayer() {
        if (player != null) {
            System.out.println("A player has already been created.");
            return;
        }

        String name = Utils.readNonEmptyString(input, "Enter your player name: ");
        player = new Player(name);
        int chosenClass = Utils.readInt(input, "-----------------------------\n Which class do you want to pick?:\n\n(1) Melee, 100 max health points start with: \nWooden sword (5 damage)\n\n(2) Mage, 75 max health points  start with:\nFire wand (2-5 damage, causes fire debuff that takes 5 damage each turn for 3 turns)\n\n(3) Range, 85 max health points starts with: \nBow (9 damage, 35% miss chance )\n\n");
        while (running) {
            if (chosenClass == 1) { 
                player.setMaxHealth(100);
                invetoryUtils.addItemToInvetory(new I_wodenSword(), 1);
                break;
            } else if (chosenClass == 2) { 
                player.setMaxHealth(75);
                invetoryUtils.addItemToInvetory(new I_FireStaff(), 1);
                break;
            } else if (chosenClass == 3) { 
                player.setMaxHealth(85);
                invetoryUtils.addItemToInvetory(new I_Bow(), 1);
                break;
            } else {
                chosenClass = Utils.readInt(input,chosenClass + " is not a valid number, please choose a number between 1 and 3\n\n");
            }
        }
        System.out.println("Player created successfully.");
        System.out.println("Welcome, " + player.getName() + "!");
    }
    /**
     * Displays current player information.
     */
    private void viewPlayer() {
        if (player == null) {
            System.out.println("No player has been created yet.");
            return;
        }

        Utils.printHeader("PLAYER INFO");
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("Class: " + player.getClass());
        System.out.println("Theme: " + (player.getGameMode() == null ? "Not selected" : player.getGameMode().getDisplayName()));
        System.out.println("Invetory: ");
        for (int i = 0; i < player.getInvetory().size(); i ++)
        {
            if (player.getInvetory().get(i).amount == 1)
                System.out.println("Item " + (i+1) + ": 1 " + player.getInvetory().get(i).name);
            else
                System.out.println("Item " + (i+1) + ": " + player.getInvetory().get(i).amount + " " + player.getInvetory().get(i).name + "s");
        }
    }

    /**
     * Allows the user to choose a theme for the project.
     */
    private void startMission() {
        if (player == null) {
            System.out.println("Create a player first before choosing a theme.");
            return;
        }

        System.out.println();
        System.out.println("Choose your theme:");
        System.out.println("1. Fantasy Dungeon");
        System.out.println("2. Cyber Hacker");
        System.out.println("3. Space Explorer");

        int choice = Utils.readInt(input, "Enter your theme choice: ");

        switch (choice) {
            case 1:
                player.setGameMode(GameMode.FANTASY_DUNGEON);
                break;
            case 2:
                player.setGameMode(GameMode.CYBER_HACKER);
                break;
            case 3:
                player.setGameMode(GameMode.SPACE_EXPLORER);
                break;
            default:
                System.out.println("Invalid theme choice.");
                return;
        }

        System.out.println("Theme selected: " + player.getGameMode().getDisplayName() + "\nLets fight!\n");
        System.out.println(player.getName() + " is getting ready to fight...\n\n");

        Mission mission = new Mission(player.getGameMode());
        for (int i = 0; i < mission.getEnemies().size();i++)
        {
            Enemy enemie = mission.getEnemies().get(i);
            int fightChoice = enemie.encounterMessage(input);
            boolean fighting = fightChoice == 1 ? true : false;
            if (fighting == false && Math.random() < (0 + mission.getEvades() * 0.1))
            {
                fighting = true;
                enemie.fleeFailMessage();
            }
            if (fighting == true)
            {
                enemie.attackEnemy(input);
            }
        }

        System.out.println("Mission accomplished! \n\n");

        mission.reward();
    }
    public void lose(String message)
    {
        System.out.println(message + "\n");
        exitGame();
    }
    /**
     * Ends the game loop.
     */
    private void exitGame() {
        System.out.println("Exiting program. Thanks for playing.");
        running = false;
    }
}
