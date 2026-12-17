import java.util.Random;
import java.util.Scanner;

public class EmpireBuilder {

    static Scanner input = new Scanner(System.in);
    static Random random = new Random();

    // GAME SETTINGS
    static final int MAX_DAYS = 30;

    // KINGDOM RESOURCES
    static int gold = 500;
    static int food = 300;
    static int wood = 200;
    static int stone = 100;

    // KINGDOM STATUS
    static int population = 20;
    static int happiness = 80;
    static int defense = 20;

    // BUILDINGS
    static int farms = 1;
    static int lumberMills = 1;
    static int quarries = 1;
    static int houses = 1;
    static int markets = 1;
    static int barracks = 1;

    // TECHNOLOGY LEVELS
    static int agricultureLevel = 0;
    static int engineeringLevel = 0;
    static int commerceLevel = 0;

    // RIVAL KINGDOM
    static String rivalName = "Shadow Empire";
    static int rivalPower = 30;

    // GAME PROGRESS
    static int day = 1;
    static boolean gatheredToday = false;
    static boolean gameRunning = true;

    // =========================================
    // MAIN METHOD
    // =========================================

    public static void main(String[] args) {

        showTitle();

        System.out.println("\nWelcome, ruler!");
        System.out.println("Your journey to build a powerful kingdom begins.");
        System.out.println("\nYour rival is the " + rivalName + ".");

        System.out.print("\nEnter your kingdom name: ");
        String kingdomName = input.nextLine().trim();

        if (kingdomName.isEmpty()) {
            kingdomName = "Kingdom of Valor";
        }

        System.out.println("\n========================================");
        System.out.println("       WELCOME TO " + kingdomName.toUpperCase());
        System.out.println("========================================");

        while (gameRunning && day <= MAX_DAYS) {

            showDashboard(kingdomName);
            showMainMenu();

            int choice = readInt("Choose an action: ");

            switch (choice) {

                case 1:
                    collectResources();
                    break;

                case 2:
                    buildStructures();
                    break;

                case 3:
                    managePopulation();
                    break;

                case 4:
                    researchTechnology();
                    break;

                case 5:
                    tradeResources();
                    break;

                case 6:
                    showKingdomInformation();
                    break;

                case 7:
                    endTurn(kingdomName);
                    break;

                case 8:
                    System.out.println("\nAre you sure you want to exit?");
                    System.out.println("[1] Yes");
                    System.out.println("[2] No");

                    int exitChoice = readInt("Choose: ");

                    if (exitChoice == 1) {
                        gameRunning = false;
                        System.out.println("\nThank you for playing!");
                    }
                    break;

                default:
                    System.out.println("\nInvalid choice. Try again.");
            }

            if (population <= 0 || happiness <= 0) {
                gameOver(kingdomName);
                break;
            }

            if (food < 0) {
                food = 0;
            }
        }

        input.close();
    }

    // =========================================
    // TITLE
    // =========================================

    static void showTitle() {

        System.out.println("\n");
        System.out.println("============================================");
        System.out.println("              EMPIRE BUILDER");
        System.out.println("              RISE OF A KINGDOM");
        System.out.println("============================================");
        System.out.println("          BUILD. MANAGE. CONQUER.");
        System.out.println("============================================");
    }

    // =========================================
    // DASHBOARD
    // =========================================

    static void showDashboard(String kingdomName) {

        System.out.println("\n\n============================================");
        System.out.println("             " + kingdomName.toUpperCase());
        System.out.println("============================================");

        System.out.println("DAY: " + day + " / " + MAX_DAYS);

        System.out.println("--------------------------------------------");
        System.out.println("              RESOURCES");
        System.out.println("--------------------------------------------");

        System.out.println("Gold:       " + gold);
        System.out.println("Food:       " + food);
        System.out.println("Wood:       " + wood);
        System.out.println("Stone:      " + stone);

        System.out.println("--------------------------------------------");
        System.out.println("             KINGDOM STATUS");
        System.out.println("--------------------------------------------");

        System.out.println("Population: " + population);
        System.out.println("Happiness:  " + happiness + "%");
        System.out.println("Defense:    " + defense);

        System.out.println("--------------------------------------------");
        System.out.println("             RIVAL KINGDOM");
        System.out.println("--------------------------------------------");

        System.out.println(rivalName + " Power: " + rivalPower);

        System.out.println("============================================");
    }

    // =========================================
    // MAIN MENU
    // =========================================

    static void showMainMenu() {

        System.out.println("\n============== MAIN MENU ==============");
        System.out.println("[1] Collect Resources");
        System.out.println("[2] Build Structures");
        System.out.println("[3] Manage Population");
        System.out.println("[4] Research Technology");
        System.out.println("[5] Trade Resources");
        System.out.println("[6] Kingdom Information");
        System.out.println("[7] End Turn");
        System.out.println("[8] Exit Game");
        System.out.println("=======================================");
    }

    // =========================================
    // COLLECT RESOURCES
    // =========================================

    static void collectResources() {

        if (gatheredToday) {
            System.out.println("\nYou have already gathered resources today!");
            return;
        }

        System.out.println("\n========== COLLECT RESOURCES ==========");
        System.out.println("[1] Gather Food");
        System.out.println("[2] Gather Wood");
        System.out.println("[3] Gather Stone");
        System.out.println("[4] Collect Gold");
        System.out.println("[5] Back");

        int choice = readInt("Choose: ");

        switch (choice) {

            case 1:
                food += 50;
                System.out.println("\nYou collected 50 food!");
                break;

            case 2:
                wood += 40;
                System.out.println("\nYou collected 40 wood!");
                break;

            case 3:
                stone += 30;
                System.out.println("\nYou collected 30 stone!");
                break;

            case 4:
                gold += 60;
                System.out.println("\nYou collected 60 gold!");
                break;

            case 5:
                return;

            default:
                System.out.println("\nInvalid choice.");
                return;
        }

        gatheredToday = true;
    }

    // =========================================
    // BUILD STRUCTURES
    // =========================================

    static void buildStructures() {

        boolean building = true;

        while (building) {

            System.out.println("\n========== BUILD STRUCTURES ==========");

            System.out.println("Your Gold: " + gold);
            System.out.println("Your Wood: " + wood);
            System.out.println("Your Stone: " + stone);

            System.out.println("\n[1] Farm");
            System.out.println("    Cost: 100 Gold, 50 Wood");

            System.out.println("[2] Lumber Mill");
            System.out.println("    Cost: 120 Gold, 40 Wood");

            System.out.println("[3] Quarry");
            System.out.println("    Cost: 150 Gold, 50 Wood");

            System.out.println("[4] House");
            System.out.println("    Cost: 100 Gold, 30 Wood");

            System.out.println("[5] Market");
            System.out.println("    Cost: 200 Gold, 50 Wood");

            System.out.println("[6] Barracks");
            System.out.println("    Cost: 250 Gold, 100 Wood, 50 Stone");

            System.out.println("[7] Back");

            int choice = readInt("\nChoose a structure: ");

            switch (choice) {

                case 1:
                    if (canAfford(100, 50, 0)) {

                        spendResources(100, 50, 0);
                        farms++;

                        System.out.println("\nFarm constructed successfully!");

                    } else {
                        insufficientResources();
                    }
                    break;

                case 2:
                    if (canAfford(120, 40, 0)) {

                        spendResources(120, 40, 0);
                        lumberMills++;

                        System.out.println("\nLumber Mill constructed!");

                    } else {
                        insufficientResources();
                    }
                    break;

                case 3:
                    if (canAfford(150, 50, 0)) {

                        spendResources(150, 50, 0);
                        quarries++;

                        System.out.println("\nQuarry constructed!");

                    } else {
                        insufficientResources();
                    }
                    break;

                case 4:
                    if (canAfford(100, 30, 0)) {

                        spendResources(100, 30, 0);
                        houses++;

                        System.out.println("\nHouse constructed!");
                        System.out.println("Population capacity increased.");

                    } else {
                        insufficientResources();
                    }
                    break;

                case 5:
                    if (canAfford(200, 50, 0)) {

                        spendResources(200, 50, 0);
                        markets++;

                        System.out.println("\nMarket constructed!");

                    } else {
                        insufficientResources();
                    }
                    break;

                case 6:
                    if (canAfford(250, 100, 50)) {

                        spendResources(250, 100, 50);
                        barracks++;
                        defense += 20;

                        System.out.println("\nBarracks constructed!");
                        System.out.println("Defense increased by 20.");

                    } else {
                        insufficientResources();
                    }
                    break;

                case 7:
                    building = false;
                    break;

                default:
                    System.out.println("\nInvalid choice.");
            }
        }
    }

    // =========================================
    // RESOURCE COST FUNCTIONS
    // =========================================

    static boolean canAfford(int g, int w, int s) {

        return gold >= g && wood >= w && stone >= s;
    }

    static void spendResources(int g, int w, int s) {

        gold -= g;
        wood -= w;
        stone -= s;
    }

    static void insufficientResources() {

        System.out.println("\nNot enough resources!");
        System.out.println("Collect more resources or trade.");
    }

    // =========================================
    // POPULATION MANAGEMENT
    // =========================================

    static void managePopulation() {

        System.out.println("\n========== POPULATION MANAGEMENT ==========");

        int capacity = houses * 20;

        System.out.println("Current Population: " + population);
        System.out.println("Housing Capacity: " + capacity);
        System.out.println("Happiness: " + happiness + "%");

        System.out.println("\n[1] Organize Festival");
        System.out.println("    Cost: 100 Gold");
        System.out.println("    Happiness: +15");

        System.out.println("\n[2] Distribute Food");
        System.out.println("    Cost: 50 Food");
        System.out.println("    Happiness: +10");

        System.out.println("\n[3] Back");

        int choice = readInt("\nChoose: ");

        switch (choice) {

            case 1:
                if (gold >= 100) {

                    gold -= 100;
                    happiness = Math.min(100, happiness + 15);

                    System.out.println("\nThe citizens enjoyed the festival!");
                    System.out.println("Happiness increased.");

                } else {
                    System.out.println("\nNot enough gold!");
                }
                break;

            case 2:
                if (food >= 50) {

                    food -= 50;
                    happiness = Math.min(100, happiness + 10);

                    System.out.println("\nFood was distributed!");
                    System.out.println("Citizens are happier.");

                } else {
                    System.out.println("\nNot enough food!");
                }
                break;

            case 3:
                break;

            default:
                System.out.println("\nInvalid choice.");
        }
    }

    // =========================================
    // TECHNOLOGY RESEARCH
    // =========================================

    static void researchTechnology() {

        boolean researching = true;

        while (researching) {

            System.out.println("\n========== TECHNOLOGY RESEARCH ==========");

            System.out.println("Agriculture Level: " + agricultureLevel);
            System.out.println("Engineering Level: " + engineeringLevel);
            System.out.println("Commerce Level: " + commerceLevel);

            System.out.println("\n[1] Advanced Agriculture");
            System.out.println("    Cost: 150 Gold, 50 Wood");
            System.out.println("    Improves farm production.");

            System.out.println("\n[2] Advanced Engineering");
            System.out.println("    Cost: 200 Gold, 50 Stone");
            System.out.println("    Improves kingdom defense.");

            System.out.println("\n[3] Advanced Commerce");
            System.out.println("    Cost: 200 Gold, 50 Wood");
            System.out.println("    Improves market production.");

            System.out.println("\n[4] Back");

            int choice = readInt("\nChoose research: ");

            switch (choice) {

                case 1:
                    if (agricultureLevel >= 3) {
                        System.out.println("\nMaximum agriculture level reached!");
                    } else if (gold >= 150 && wood >= 50) {

                        gold -= 150;
                        wood -= 50;
                        agricultureLevel++;

                        System.out.println("\nAgriculture upgraded!");
                    } else {
                        insufficientResources();
                    }
                    break;

                case 2:
                    if (engineeringLevel >= 3) {
                        System.out.println("\nMaximum engineering level reached!");
                    } else if (gold >= 200 && stone >= 50) {

                        gold -= 200;
                        stone -= 50;
                        engineeringLevel++;

                        defense += 10;

                        System.out.println("\nEngineering upgraded!");
                        System.out.println("Defense increased by 10.");
                    } else {
                        insufficientResources();
                    }
                    break;

                case 3:
                    if (commerceLevel >= 3) {
                        System.out.println("\nMaximum commerce level reached!");
                    } else if (gold >= 200 && wood >= 50) {

                        gold -= 200;
                        wood -= 50;
                        commerceLevel++;

                        System.out.println("\nCommerce upgraded!");
                    } else {
                        insufficientResources();
                    }
                    break;

                case 4:
                    researching = false;
                    break;

                default:
                    System.out.println("\nInvalid choice.");
            }
        }
    }

    // =========================================
    // TRADE SYSTEM
    // =========================================

    static void tradeResources() {

        System.out.println("\n========== KINGDOM TRADING ==========");

        System.out.println("Your Gold: " + gold);

        System.out.println("\n[1] Buy 50 Food - 50 Gold");
        System.out.println("[2] Buy 30 Wood - 60 Gold");
        System.out.println("[3] Buy 20 Stone - 70 Gold");
        System.out.println("[4] Sell 50 Food - 40 Gold");
        System.out.println("[5] Sell 30 Wood - 50 Gold");
        System.out.println("[6] Sell 20 Stone - 60 Gold");
        System.out.println("[7] Back");

        int choice = readInt("\nChoose a trade: ");

        switch (choice) {

            case 1:
                if (gold >= 50) {
                    gold -= 50;
                    food += 50;
                    System.out.println("\nYou bought 50 food!");
                } else {
                    System.out.println("\nNot enough gold!");
                }
                break;

            case 2:
                if (gold >= 60) {
                    gold -= 60;
                    wood += 30;
                    System.out.println("\nYou bought 30 wood!");
                } else {
                    System.out.println("\nNot enough gold!");
                }
                break;

            case 3:
                if (gold >= 70) {
                    gold -= 70;
                    stone += 20;
                    System.out.println("\nYou bought 20 stone!");
                } else {
                    System.out.println("\nNot enough gold!");
                }
                break;

            case 4:
                if (food >= 50) {
                    food -= 50;
                    gold += 40;
                    System.out.println("\nYou sold 50 food!");
                } else {
                    System.out.println("\nNot enough food!");
                }
                break;

            case 5:
                if (wood >= 30) {
                    wood -= 30;
                    gold += 50;
                    System.out.println("\nYou sold 30 wood!");
                } else {
                    System.out.println("\nNot enough wood!");
                }
                break;

            case 6:
                if (stone >= 20) {
                    stone -= 20;
                    gold += 60;
                    System.out.println("\nYou sold 20 stone!");
                } else {
                    System.out.println("\nNot enough stone!");
                }
                break;

            case 7:
                break;

            default:
                System.out.println("\nInvalid choice.");
        }
    }

    // =========================================
    // KINGDOM INFORMATION
    // =========================================

    static void showKingdomInformation() {

        System.out.println("\n========== KINGDOM INFORMATION ==========");

        System.out.println("\nBUILDINGS");

        System.out.println("Farms:       " + farms);
        System.out.println("Lumber Mills:" + lumberMills);
        System.out.println("Quarries:    " + quarries);
        System.out.println("Houses:      " + houses);
        System.out.println("Markets:     " + markets);
        System.out.println("Barracks:    " + barracks);

        System.out.println("\nTECHNOLOGY");

        System.out.println("Agriculture: " + agricultureLevel + "/3");
        System.out.println("Engineering: " + engineeringLevel + "/3");
        System.out.println("Commerce:    " + commerceLevel + "/3");

        System.out.println("\nKINGDOM DEFENSE: " + defense);

        System.out.println("\nRIVAL KINGDOM");

        System.out.println("Name: " + rivalName);
        System.out.println("Power: " + rivalPower);

        System.out.println("\n=========================================");
    }

    // =========================================
    // END TURN
    // =========================================

    static void endTurn(String kingdomName) {

        System.out.println("\n========================================");
        System.out.println("            END OF DAY " + day);
        System.out.println("========================================");

        // FARM PRODUCTION
        int foodProduced = farms * (30 + agricultureLevel * 10);
        food += foodProduced;

        System.out.println("Farm production: +" + foodProduced + " Food");

        // LUMBER PRODUCTION
        int woodProduced = lumberMills * 20;
        wood += woodProduced;

        System.out.println("Lumber production: +" + woodProduced + " Wood");

        // QUARRY PRODUCTION
        int stoneProduced = quarries * 15;
        stone += stoneProduced;

        System.out.println("Quarry production: +" + stoneProduced + " Stone");

        // MARKET PRODUCTION
        int goldProduced = markets * (25 + commerceLevel * 15);
        gold += goldProduced;

        System.out.println("Market income: +" + goldProduced + " Gold");

        // TAX INCOME
        int tax = population * 2;
        gold += tax;

        System.out.println("Tax income: +" + tax + " Gold");

        // FOOD CONSUMPTION
        int foodConsumed = population;

        food -= foodConsumed;

        System.out.println("Food consumption: -" + foodConsumed + " Food");

        // POPULATION GROWTH
        int capacity = houses * 20;

        if (food >= 20 && happiness >= 70 && population < capacity) {

            population += 2;

            if (population > capacity) {
                population = capacity;
            }

            System.out.println("\nYour population has increased!");
        }

        // FOOD SHORTAGE
        if (food < 0) {

            food = 0;
            happiness -= 10;
            population -= 2;

            System.out.println("\nWARNING! FOOD SHORTAGE!");
            System.out.println("Happiness decreased by 10.");
            System.out.println("Population decreased by 2.");
        }

        // NATURAL HAPPINESS RECOVERY
        if (food > 50 && happiness < 100) {
            happiness = Math.min(100, happiness + 2);
        }

        // RANDOM EVENT
        triggerRandomEvent();

        // RIVAL KINGDOM DEVELOPMENT
        rivalPower += random.nextInt(6) + 1;

        System.out.println("\n" + rivalName + " is becoming stronger!");
        System.out.println("Rival power: " + rivalPower);

        // CHECK INVASION
        if (random.nextInt(100) < 15) {
            rivalInvasion();
        }

        // LIMIT VALUES
        happiness = Math.max(0, Math.min(100, happiness));
        population = Math.max(0, population);

        System.out.println("\n========================================");
        System.out.println("             DAY COMPLETED");
        System.out.println("========================================");

        // CHECK DEFEAT
        if (population <= 0 || happiness <= 0) {
            return;
        }

        // NEXT DAY
        day++;
        gatheredToday = false;

        // CHECK VICTORY
        if (day > MAX_DAYS) {
            checkVictory(kingdomName);
        }
    }

    // =========================================
    // RANDOM EVENTS
    // =========================================

    static void triggerRandomEvent() {

        System.out.println("\n========== RANDOM EVENT ==========");

        int event = random.nextInt(6);

        switch (event) {

            case 0:
                System.out.println("GOLDEN HARVEST!");

                int bonusFood = 50;
                food += bonusFood;

                System.out.println("You received +" + bonusFood + " Food!");
                break;

            case 1:
                System.out.println("DROUGHT!");

                int lostFood = Math.min(food, 50);
                food -= lostFood;

                System.out.println("You lost " + lostFood + " Food!");
                break;

            case 2:
                System.out.println("TRAVELING MERCHANT!");

                gold += 100;

                System.out.println("A merchant donated 100 Gold!");
                break;

            case 3:
                System.out.println("CITIZEN REBELLION!");

                happiness -= 15;

                System.out.println("Happiness decreased by 15!");
                break;

            case 4:
                System.out.println("RESOURCE DISCOVERY!");

                wood += 30;
                stone += 20;

                System.out.println("You discovered 30 Wood and 20 Stone!");
                break;

            case 5:
                System.out.println("PEACEFUL DAY!");

                happiness = Math.min(100, happiness + 10);

                System.out.println("Happiness increased by 10!");
                break;
        }

        System.out.println("==================================");
    }

    // =========================================
    // RIVAL INVASION
    // =========================================

    static void rivalInvasion() {

        System.out.println("\n========================================");
        System.out.println("             ENEMY INVASION!");
        System.out.println("========================================");

        System.out.println(rivalName + " is attacking your kingdom!");

        int enemyAttack = rivalPower + random.nextInt(21);

        System.out.println("Enemy attack power: " + enemyAttack);
        System.out.println("Your defense: " + defense);

        if (defense >= enemyAttack) {

            System.out.println("\nVICTORY!");
            System.out.println("Your kingdom successfully defended itself.");

            gold += 50;
            happiness = Math.min(100, happiness + 5);

            System.out.println("You received 50 Gold!");

        } else {

            System.out.println("\nDEFEAT!");
            System.out.println("Your kingdom suffered an invasion.");

            int lostGold = Math.min(gold, 100);
            int lostFood = Math.min(food, 50);

            gold -= lostGold;
            food -= lostFood;

            happiness -= 10;

            System.out.println("You lost " + lostGold + " Gold.");
            System.out.println("You lost " + lostFood + " Food.");
            System.out.println("Happiness decreased by 10.");
        }

        System.out.println("========================================");
    }

    // =========================================
    // VICTORY CONDITIONS
    // =========================================

    static void checkVictory(String kingdomName) {

        System.out.println("\n\n");
        System.out.println("========================================");
        System.out.println("          CAMPAIGN COMPLETED");
        System.out.println("========================================");

        System.out.println("Kingdom: " + kingdomName);
        System.out.println("Population: " + population);
        System.out.println("Happiness: " + happiness + "%");
        System.out.println("Gold: " + gold);

        if (population >= 100 &&
            happiness >= 70 &&
            gold >= 1000) {

            System.out.println("\n========================================");
            System.out.println("             KINGDOM VICTORY!");
            System.out.println("========================================");

            System.out.println("Congratulations, Ruler!");
            System.out.println("You successfully built a powerful kingdom!");
            System.out.println("Your kingdom will be remembered in history.");

        } else {

            System.out.println("\n========================================");
            System.out.println("             VICTORY FAILED");
            System.out.println("========================================");

            System.out.println("Your kingdom survived 30 days,");
            System.out.println("but you did not complete all objectives.");

            System.out.println("\nREQUIREMENTS:");

            System.out.println("Population: 100 (Current: " + population + ")");
            System.out.println("Happiness: 70% (Current: " + happiness + "%)");
            System.out.println("Gold: 1000 (Current: " + gold + ")");
        }

        gameRunning = false;
    }

    // =========================================
    // GAME OVER
    // =========================================

    static void gameOver(String kingdomName) {

        System.out.println("\n\n");
        System.out.println("========================================");
        System.out.println("             KINGDOM FALLEN");
        System.out.println("========================================");

        System.out.println("Your kingdom, " + kingdomName + ", has collapsed.");

        if (population <= 0) {
            System.out.println("There are no citizens left in your kingdom.");
        }

        if (happiness <= 0) {
            System.out.println("Your citizens have lost all hope.");
        }

        System.out.println("\nGAME OVER!");
        System.out.println("You survived until Day " + day + ".");

        gameRunning = false;
    }

    // =========================================
    // INPUT VALIDATION
    // =========================================

    static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String value = input.nextLine().trim();

            try {

                return Integer.parseInt(value);

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }
}