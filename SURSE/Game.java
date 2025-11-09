import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Game {
    private int playerRow;
    private int playerCol;
    private boolean gameRunning;
    private boolean gridfixed;
    private static ArrayList<Account> accounts;
    private static Character selectedCharacter;
    private Grid grid;
//    public static void main(String[] args) {
//        Game game = new Game();
//        game.run();
//    }
    public void run() {
        //Grid grid=Grid.createGrid(5,5);
        gameRunning = true;
        gridfixed = true;
        accounts = JsonInput.deserializeAccounts();

        if (accounts == null || accounts.isEmpty()) {
            System.out.println("Nu exista conturi disponibile. Iesire din aplicatie.");
            return;
        }

        Account authenticatedAccount = authenticateUser();
        if (authenticatedAccount == null) {
            System.out.println("Autentificare eșuata. Iesire din aplicatie.");
            return;
        }

        selectCharacter(authenticatedAccount);
        System.out.println("\nPersonajul " + selectedCharacter.getName() + " este gata de joc!");

        Inceput();
    }

    private static Account authenticateUser() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Introduceti email-ul:");
            String email = scanner.nextLine();

            System.out.println("Introduceti parola:");
            String password = scanner.nextLine();

            for (Account account : accounts) {
                if (account.getInformation().getCredentials().getEmail().equals(email) &&
                        account.getInformation().getCredentials().getPassword().equals(password)) {
                    System.out.println("Autentificare reușita! Bun venit, " + account.getInformation().getName());
                    return account;
                }
            }

            System.out.println("Credentiale incorecte. Incercati din nou.");
        }
    }
    private static void selectCharacter(Account account) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Personaje disponibile pentru contul " + account.getInformation().getName() + ":");
        ArrayList<Character> characters = account.getCharacters();
        for (int i = 0; i < characters.size(); i++) {
            Character character = characters.get(i);
            System.out.println((i + 1) + ". " + character.getName() + " (Nivel: " + character.getLevel() +
                    ", Experiența: " + character.getExperience() + ")");
        }

        while (true) {
            System.out.println("Alegeti un personaj introducand numarul sau:");
            if(scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                if (choice >= 1 && choice <= characters.size()) {
                    selectedCharacter = characters.get(choice - 1);
                    System.out.println("Ati selectat personajul: " + selectedCharacter.getName());
                    break;
                } else {
                    System.out.println("Selectie invalida. Incercati din nou.");
                }
            }
            else {
                System.out.println("Selectie invalida. Incercati din nou.");
                scanner.nextLine();
            }
        }
      //  scanner.close();
    }
    public void Inceput(){
        if(gridfixed) {
            grid = Grid.generateFixedGrid();
        }
        else {
                Random rand = new Random();
                int x=rand.nextInt(4)+5;
                grid = Grid.createGrid(x,x,true);
            }
        for (int i = 0; i < grid.size(); i++) {
            for (int j = 0; j < grid.get(i).size(); j++) {
                if (grid.get(i).get(j).getType() == CellEntityType.PLAYER) {
                    playerRow = i;
                    playerCol = j;
                    break;
                    }
                }
            }
        grid.displayGrid();
        Scanner scanner = new Scanner(System.in);
        gameRunning = true;

        while (gameRunning) {

            System.out.println("Available options:");
            if (playerRow > 0) System.out.println("1. Go North");
            if (playerRow < grid.size() - 1) System.out.println("2. Go South");
            if (playerCol > 0) System.out.println("3. Go West");
            if (playerCol < grid.get(0).size() - 1) System.out.println("4. Go East");
            System.out.println("5. Exit Game");

            System.out.print("Choose an option: ");
                if (scanner.hasNextInt()) {
                int option = scanner.nextInt();
                switch (option) {
                    case 1: // North
                        if (playerRow > 0) {
                            playerRow--;
                            try {
                                grid.goNorth();
                            } catch (ImpossibleMoveException e) {
                                System.out.println("You cant go North.");
                            }
                            System.out.println("You moved North.");
                        } else {
                            System.out.println("You cant go North.");
                            grid.movePlayer(playerRow, playerCol);
                        }
                        break;
                    case 2: // South
                        if (playerRow < grid.size() - 1) {
                            playerRow++;
                            try {
                                grid.goSouth();
                            } catch (ImpossibleMoveException e) {
                                System.out.println("You cant go South.");
                            }
                            System.out.println("You moved South.");
                        } else {
                            System.out.println("You cant go South.");
                            grid.movePlayer(playerRow, playerCol);
                        }
                        break;
                    case 3: // West
                        if (playerCol > 0) {
                            playerCol--;
                            try {
                                grid.goWest();
                            } catch (ImpossibleMoveException e) {
                                System.out.println("You cant go West.");
                            }
                            System.out.println("You moved West.");
                        } else {
                            System.out.println("You cant go West.");
                            grid.movePlayer(playerRow, playerCol);
                        }
                        break;
                    case 4: // East
                        if (playerCol < grid.get(0).size() - 1) {
                            playerCol++;
                            try {
                                grid.goEast();
                            } catch (ImpossibleMoveException e) {
                                System.out.println("You cant go East.");
                            }
                            System.out.println("You moved East.");
                        } else {
                            System.out.println("You cant go East.");
                            grid.movePlayer(playerRow, playerCol);
                        }
                        break;
                    case 5: // Exit game
                        gameRunning = false;
                        System.out.println("Exiting game.");
                        break;
                    default:
                        System.out.println("Invalid option. Try again.");
                }
                if (gameRunning == true) {
                    if (grid.getlast() == CellEntityType.SANCTUARY) {
                        System.out.println(" FOUND SANCTUARY ");
                        Random random = new Random();
                        int oldh = selectedCharacter.currentHealth;
                        int oldm = selectedCharacter.currentMana;
                        selectedCharacter.regenerateHealth(random.nextInt(selectedCharacter.maxHealth - selectedCharacter.currentHealth + 1));
                        selectedCharacter.regenerateMana(random.nextInt(selectedCharacter.maxMana - selectedCharacter.currentMana + 1));
                        System.out.println(" Health : " + oldh + "   -->  " + selectedCharacter.currentHealth +  "   |||          Mana : " + oldm + "   -->   " + selectedCharacter.currentMana);
                    }
                    if (grid.getlast() == CellEntityType.ENEMY) {
                        System.out.println("FOUND ENEMY ");
                        Random random = new Random();
                        Enemy enemy = new Enemy("Goblin", random.nextInt(selectedCharacter.maxHealth * 2), random.nextInt(selectedCharacter.maxMana * 2));
                        enemy.AddSpells();
                        selectedCharacter.AddSpells();
                        while (enemy.currentHealth > 0 && selectedCharacter.currentHealth > 0) {
                            System.out.println("Your Health :  " + selectedCharacter.currentHealth + " Your Mana : " + selectedCharacter.currentMana +"     |||||     " + "Enemy Health : " + enemy.currentHealth + "   Enemy Mana : " + enemy.currentMana);
                           // System.out.println("Enemy Health : " + enemy.currentHealth);
                            System.out.println("0 :  Normal Attack ( Basic Damage :  " + selectedCharacter.getDamage() + "  ) ");
                            System.out.println("1 :  Ability Attack");
                            if (scanner.hasNextInt()) {
                                option = scanner.nextInt();
                                int i;
                                int dmg;
                                int chardmg = selectedCharacter.getDamage();
                                if (option == 0) {
                                    enemy.receiveDamage(chardmg);
                                    if(selectedCharacter.critdmg){
                                        System.out.println("Ai avut noroc si ai dat dublu damage!");
                                    }
                                    System.out.println("Ai dat " + chardmg + " damage cu un atac obisnuit.");
                                    if(enemy.halfdmg){
                                        System.out.println("Inamicul a evitat 50% din damage ! ");
                                    }
                                } else if (option == 1 && !selectedCharacter.spells.isEmpty()) {
                                    for (i = 0; i < selectedCharacter.spells.size(); i++) {
                                        System.out.println(i + " " + selectedCharacter.spells.get(i));
                                    }
                                    if (scanner.hasNextInt()){
                                        option = scanner.nextInt();
                                    i = 0;
                                    if (option >= 0 && option < selectedCharacter.spells.size()) {
                                        switch (option) {
                                            case 0:
                                                dmg = selectedCharacter.spells.get(0).getDamage();
                                                if (selectedCharacter.spells.get(0).getClass() == Fire.class && enemy.fireImmune) {
                                                    dmg = 0;
                                                    System.out.println("Inamicul are imunitate la foc!");
                                                }
                                                if (selectedCharacter.spells.get(0).getClass() == Ice.class && enemy.iceImmune) {
                                                    dmg = 0;
                                                    System.out.println("Inamicul are imunitate la gheata!");
                                                }
                                                if (selectedCharacter.spells.get(0).getClass() == Earth.class && enemy.earthImmune) {
                                                    dmg = 0;
                                                    System.out.println("Inamicul are imunitate la pamant!");
                                                }
                                                if (selectedCharacter.currentMana >= selectedCharacter.spells.get(0).getManaCost()) {
                                                    enemy.receiveDamage(chardmg + dmg);
                                                    selectedCharacter.currentMana -= selectedCharacter.spells.get(0).manaCost;
                                                    if (selectedCharacter.critdmg) {
                                                        System.out.println("Ai avut noroc si ai dat dublu damage!");
                                                    }
                                                    if (dmg == 0) {
                                                        System.out.println("Abilitatea nu a avut efect .");
                                                        System.out.println("Ai dat doar " + chardmg + " damage");
                                                    } else {
                                                        System.out.println("Ai dat " + (chardmg + dmg) + " damage cu o abilitate de " + selectedCharacter.spells.get(0).getType());
                                                    }
                                                    if (enemy.halfdmg) {
                                                        System.out.println("Inamicul a evitat 50% din damage ! ");
                                                    }
                                                    selectedCharacter.spells.remove(0);
                                                } else {
                                                    System.out.println("Mana too low!Va fi executat un atac obisnuit!");
                                                    enemy.receiveDamage(chardmg);
                                                    if (selectedCharacter.critdmg) {
                                                        System.out.println("Ai avut noroc si ai dat dublu damage!");
                                                    }
                                                    System.out.println("Ai dat " + chardmg + " damage cu un atac obisnuit.");
                                                    if (enemy.halfdmg) {
                                                        System.out.println("Inamicul a evitat 50% din damage ! ");
                                                    }
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (selectedCharacter.spells.size() > 1) {
                                                    dmg = selectedCharacter.spells.get(1).getDamage();
                                                    if (selectedCharacter.spells.get(1).getClass() == Fire.class && enemy.fireImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la foc!");
                                                    }
                                                    if (selectedCharacter.spells.get(1).getClass() == Ice.class && enemy.iceImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la gheata!");
                                                    }
                                                    if (selectedCharacter.spells.get(1).getClass() == Earth.class && enemy.earthImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la pamant!");
                                                    }
                                                    if (selectedCharacter.currentMana >= selectedCharacter.spells.get(1).getManaCost()) {
                                                        enemy.receiveDamage(chardmg + dmg);
                                                        selectedCharacter.currentMana -= selectedCharacter.spells.get(1).manaCost;
                                                        if (selectedCharacter.critdmg) {
                                                            System.out.println("Ai avut noroc si ai dat dublu damage!");
                                                        }
                                                        if (dmg == 0) {
                                                            System.out.println("Abilitatea nu a avut efect .");
                                                            System.out.println("Ai dat doar " + chardmg + " damage");
                                                        } else {
                                                            System.out.println("Ai dat " + (chardmg + dmg) + " damage cu o abilitate de " + selectedCharacter.spells.get(1).getType());
                                                        }
                                                        if (enemy.halfdmg) {
                                                            System.out.println("Inamicul a evitat 50% din damage ! ");
                                                        }
                                                        selectedCharacter.spells.remove(1);
                                                    } else {
                                                        System.out.println("Mana too low!Va fi executat un atac obisuit!");
                                                        enemy.receiveDamage(chardmg);
                                                        if (selectedCharacter.critdmg) {
                                                            System.out.println("Ai avut noroc si ai dat dublu damage!");
                                                        }
                                                        System.out.println("Ai dat " + chardmg + " damage cu un atac obisnuit.");
                                                        if (enemy.halfdmg) {
                                                            System.out.println("Inamicul a evitat 50% din damage ! ");
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    System.out.println("Nu exista vraja!");
                                                }
                                                break;
                                            case 2:
                                                if (selectedCharacter.spells.size() > 2) {
                                                    dmg = selectedCharacter.spells.get(2).getDamage();
                                                    if (selectedCharacter.spells.get(2).getClass() == Fire.class && enemy.fireImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la foc!");
                                                    }
                                                    if (selectedCharacter.spells.get(2).getClass() == Ice.class && enemy.iceImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la gheata!");
                                                    }
                                                    if (selectedCharacter.spells.get(2).getClass() == Earth.class && enemy.earthImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la pamant!");
                                                    }
                                                    if (selectedCharacter.currentMana >= selectedCharacter.spells.get(2).getManaCost()) {
                                                        enemy.receiveDamage(chardmg + dmg);
                                                        selectedCharacter.currentMana -= selectedCharacter.spells.get(2).manaCost;
                                                        if (selectedCharacter.critdmg) {
                                                            System.out.println("Ai avut noroc si ai dat dublu damage!");
                                                        }
                                                        if (dmg == 0) {
                                                            System.out.println("Abilitatea nu a avut efect .");
                                                            System.out.println("Ai dat doar " + chardmg + " damage");
                                                        } else {
                                                            System.out.println("Ai dat " + (chardmg + dmg) + " damage cu o abilitate de " + selectedCharacter.spells.get(2).getType());
                                                        }
                                                        if (enemy.halfdmg) {
                                                            System.out.println("Inamicul a evitat 50% din damage ! ");
                                                        }
                                                        selectedCharacter.spells.remove(2);
                                                    } else {
                                                        System.out.println("Mana too low!Va fi executat un atac obisuit!");
                                                        enemy.receiveDamage(chardmg);
                                                        if (selectedCharacter.critdmg) {
                                                            System.out.println("Ai avut noroc si ai dat dublu damage!");
                                                        }
                                                        System.out.println("Ai dat " + chardmg + " damage cu un atac obisnuit.");
                                                        if (enemy.halfdmg) {
                                                            System.out.println("Inamicul a evitat 50% din damage ! ");
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    System.out.println("Nu exista vraja!");
                                                }
                                                break;
                                            case 3:
                                                if (selectedCharacter.spells.size() > 3) {
                                                    dmg = selectedCharacter.spells.get(3).getDamage();
                                                    if (selectedCharacter.spells.get(3).getClass() == Fire.class && enemy.fireImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la foc!");
                                                    }
                                                    if (selectedCharacter.spells.get(3).getClass() == Ice.class && enemy.iceImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la gheata!");
                                                    }
                                                    if (selectedCharacter.spells.get(3).getClass() == Earth.class && enemy.earthImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la pamant!");
                                                    }
                                                    if (selectedCharacter.currentMana >= selectedCharacter.spells.get(3).getManaCost()) {
                                                        enemy.receiveDamage(chardmg + dmg);
                                                        selectedCharacter.currentMana -= selectedCharacter.spells.get(3).manaCost;
                                                        if (selectedCharacter.critdmg) {
                                                            System.out.println("Ai avut noroc si ai dat dublu damage!");
                                                        }
                                                        if (dmg == 0) {
                                                            System.out.println("Abilitatea nu a avut efect .");
                                                            System.out.println("Ai dat doar " + chardmg + " damage");
                                                        } else {
                                                            System.out.println("Ai dat " + (chardmg + dmg) + " damage cu o abilitate de " + selectedCharacter.spells.get(3).getType());
                                                        }
                                                        if (enemy.halfdmg) {
                                                            System.out.println("Inamicul a evitat 50% din damage ! ");
                                                        }
                                                        selectedCharacter.spells.remove(3);
                                                    } else {
                                                        System.out.println("Mana too low!Va fi executat un atac obisuit!");
                                                        enemy.receiveDamage(chardmg);
                                                        if (selectedCharacter.critdmg) {
                                                            System.out.println("Ai avut noroc si ai dat dublu damage!");
                                                        }
                                                        System.out.println("Ai dat " + chardmg + " damage cu un atac obisnuit.");
                                                        if (enemy.halfdmg) {
                                                            System.out.println("Inamicul a evitat 50% din damage ! ");
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    System.out.println("Nu exista vraja!");
                                                }
                                                break;
                                            case 4:
                                                if (selectedCharacter.spells.size() > 4) {
                                                    dmg = selectedCharacter.spells.get(4).getDamage();
                                                    if (selectedCharacter.spells.get(4).getClass() == Fire.class && enemy.fireImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la foc!");
                                                    }
                                                    if (selectedCharacter.spells.get(4).getClass() == Ice.class && enemy.iceImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la gheata!");
                                                    }
                                                    if (selectedCharacter.spells.get(4).getClass() == Earth.class && enemy.earthImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la pamant!");
                                                    }
                                                    if (selectedCharacter.currentMana >= selectedCharacter.spells.get(4).getManaCost()) {
                                                        enemy.receiveDamage(chardmg + dmg);
                                                        selectedCharacter.currentMana -= selectedCharacter.spells.get(4).manaCost;
                                                        if (selectedCharacter.critdmg) {
                                                            System.out.println("Ai avut noroc si ai dat dublu damage!");
                                                        }
                                                        if (dmg == 0) {
                                                            System.out.println("Abilitatea nu a avut efect .");
                                                            System.out.println("Ai dat doar " + chardmg + " damage");
                                                        } else {
                                                            System.out.println("Ai dat " + (chardmg + dmg) + " damage cu o abilitate de " + selectedCharacter.spells.get(4).getType());
                                                        }
                                                        if (enemy.halfdmg) {
                                                            System.out.println("Inamicul a evitat 50% din damage ! ");
                                                        }
                                                        selectedCharacter.spells.remove(4);
                                                    } else {
                                                        System.out.println("Mana too low!Va fi executat un atac obisuit!");
                                                        enemy.receiveDamage(chardmg);

                                                        if (selectedCharacter.critdmg) {
                                                            System.out.println("Ai avut noroc si ai dat dublu damage!");
                                                        }
                                                        System.out.println("Ai dat " + chardmg + " damage cu un atac obisnuit.");
                                                        if (enemy.halfdmg) {
                                                            System.out.println("Inamicul a evitat 50% din damage ! ");
                                                        }
                                                        break;

                                                    }
                                                } else {
                                                    System.out.println("Nu exista vraja!");
                                                }
                                                break;
                                            case 5:
                                                if (selectedCharacter.spells.size() > 5) {
                                                    dmg = selectedCharacter.spells.get(5).getDamage();
                                                    if (selectedCharacter.spells.get(5).getClass() == Fire.class && enemy.fireImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la foc!");
                                                    }
                                                    if (selectedCharacter.spells.get(5).getClass() == Ice.class && enemy.iceImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la gheata!");
                                                    }
                                                    if (selectedCharacter.spells.get(5).getClass() == Earth.class && enemy.earthImmune) {
                                                        dmg = 0;
                                                        System.out.println("Inamicul are imunitate la pamant!");
                                                    }
                                                    if (selectedCharacter.currentMana >= selectedCharacter.spells.get(5).getManaCost()) {
                                                        enemy.receiveDamage(selectedCharacter.getDamage() + dmg);
                                                        selectedCharacter.currentMana -= selectedCharacter.spells.get(5).manaCost;
                                                        if (selectedCharacter.critdmg) {
                                                            System.out.println("Ai avut noroc si ai dat dublu damage!");
                                                        }
                                                        if (dmg == 0) {
                                                            System.out.println("Abilitatea nu a avut efect .");
                                                            System.out.println("Ai dat doar " + chardmg + " damage");
                                                        } else {
                                                            System.out.println("Ai dat " + (chardmg + dmg) + " damage cu o abilitate de " + selectedCharacter.spells.get(5).getType());
                                                        }
                                                        if (enemy.halfdmg) {
                                                            System.out.println("Inamicul a evitat 50% din damage ! ");
                                                        }
                                                        selectedCharacter.spells.remove(5);
                                                    } else {
                                                        System.out.println("Mana too low!Va fi executat un atac obisuit!");
                                                        enemy.receiveDamage(chardmg);
                                                        if (selectedCharacter.critdmg) {
                                                            System.out.println("Ai avut noroc si ai dat dublu damage!");
                                                        }
                                                        System.out.println("Ai dat " + chardmg + " damage cu un atac obisnuit!");
                                                        if (enemy.halfdmg) {
                                                            System.out.println("Inamicul a evitat 50% din damage ! ");
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    System.out.println("Nu exista vraja!");
                                                }
                                                break;
                                            default:
                                                System.out.println("Opțiunea selectata nu este valida.");
                                                break;

                                        }
                                    } else {
                                        System.out.println("Optiunea trebuie sa fie intre 0 si " + (selectedCharacter.spells.size() - 1));
                                    }
                                } else {
                                        System.out.println("Selectie invalida ! ");
                                        scanner.nextLine();
                                    }
                                } else if (selectedCharacter.spells.isEmpty() && option <= 1) {
                                    System.out.println("Nu mai exista vraji!Se va efectua un atac obisuit!");
                                    enemy.receiveDamage(chardmg);
                                    if(selectedCharacter.critdmg){
                                        System.out.println("Ai avut noroc si ai dat dublu damage!");
                                    }
                                    System.out.println("Ai dat " + chardmg + " damage cu un atac obisnuit!" );
                                    if(enemy.halfdmg){
                                        System.out.println("Inamicul a evitat 50% din damage ! ");
                                    }
                                }
                                else {
                                    System.out.println("Selectie invalida ! ");
                                    scanner.nextLine();
                                }
                                if (enemy.currentHealth > 0 && option <= selectedCharacter.spells.size()) {
                                    //System.out.println("Inamic: " + "Health = " + enemy.currentHealth + " Mana = " + enemy.currentMana);
                                    Random random1 = new Random();
                                    int dmg2;
                                    int opt = random1.nextInt(2);
                                    int dmgdefault = enemy.getDamage();
                                    if (opt == 0) {
                                        selectedCharacter.currentHealth -= dmgdefault;
                                        System.out.println("Inamicul a dat " + dmgdefault + " damage cu un atac obisnuit.");
                                    } else if (opt == 1) {
                                        if(enemy.spells.size() - 1 > 0) {
                                        int nr = random1.nextInt(enemy.spells.size() - 1);
                                        if (enemy.currentMana > enemy.spells.get(nr).getManaCost()) {
                                            dmg2 = enemy.spells.get(nr).getDamage();
                                            if (enemy.spells.get(nr).getClass() == Fire.class && selectedCharacter.fireImmune) {
                                                dmg2 = 0;
                                            }
                                            if (enemy.spells.get(nr).getClass() == Ice.class && selectedCharacter.iceImmune) {
                                                dmg2 = 0;
                                            }
                                            if (enemy.spells.get(nr).getClass() == Earth.class && selectedCharacter.earthImmune) {
                                                dmg2 = 0;
                                            }
                                            selectedCharacter.receiveDamage(dmgdefault + dmg2);
                                            if (selectedCharacter.halfdmg) {
                                                System.out.println("Ai avut noroc si ai primit doar 50% din dmg!");
                                            }
                                            enemy.currentMana -= enemy.spells.get(nr).manaCost;
                                            enemy.spells.remove(nr);
                                            System.out.println("Inamicul a dat " + (dmgdefault + dmg2) + " damage cu o abilitate.");
                                        }
                                        else {
                                            selectedCharacter.receiveDamage(dmgdefault);
                                            System.out.println("Inamicul a dat " + dmgdefault + " damage cu un atac obisnuit.");
                                        }
                                        } else {
                                            selectedCharacter.receiveDamage(dmgdefault);
                                            System.out.println("Inamicul a dat " + dmgdefault + " damage cu un atac obisnuit.");
                                        }
                                    }
                                }
                                if (enemy.currentHealth <= 0) {
                                    System.out.println("Ai invins inamicul!");
                                    int oldh = selectedCharacter.currentHealth;
                                    int oldm = selectedCharacter.currentMana;
                                    selectedCharacter.spells.clear();
                                    if (selectedCharacter.currentHealth * 2 >= selectedCharacter.maxHealth) {
                                        selectedCharacter.currentHealth = selectedCharacter.maxHealth;
                                    } else {
                                        selectedCharacter.currentHealth *= 2;
                                    }
                                    selectedCharacter.currentMana = selectedCharacter.maxMana;
                                    selectedCharacter.experience += (random.nextInt(40) +10);
                                    if (selectedCharacter.experience > 60) {
                                        selectedCharacter.levelUp(selectedCharacter.getClass());
                                        System.out.println("Ai dat level up ! Caracterul   " + selectedCharacter.getName() + "   a ajuns la nivelul : " +  selectedCharacter.level + "  si are experienta :  "+ selectedCharacter.experience);
                                    }
                                    else {
                                        System.out.println("Experienta : " + selectedCharacter.experience);
                                    }
                                    System.out.println("Viata curenta : " + oldh + "    -->   " + selectedCharacter.currentHealth + "       |||||          Mana curenta : " + oldm + "    -->   " + selectedCharacter.currentMana);
                                }
                            }
                            else {
                                System.out.println("Input invalid!Incercati din nou!");
                                scanner.nextLine();
                            }
                        }
                        if (selectedCharacter.currentHealth <= 0) {
                            System.out.println("Ai fost invins!");
                            run();
                        }
                    }

                    if (grid.getlast() == CellEntityType.PORTAL) {
                        System.out.println(" FOUND PORTAL ");
                        System.out.println("Congratulations! You've reached the finish!");
                        selectedCharacter.currentHealth = selectedCharacter.maxHealth;
                        selectedCharacter.currentMana = selectedCharacter.maxMana;
                        gameRunning = false;
                        gridfixed = false;
                        //scanner.close();
                        Inceput();
                    }
                    if (gameRunning) {
                        grid.displayGrid();
                    }
                }
            }
            else{
                System.out.println("Input invalid,incercati din nou!");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

}