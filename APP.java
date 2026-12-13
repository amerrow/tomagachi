import java.util.Scanner;
public class APP {
    private static Guy player;
    public static Scanner input = new Scanner(System.in);
    private static int day = 1;
    private static int quota = (int) (day * 1.4 * 50 + (int)(Math.random()*(40-1+1)+1));

    public static void main(String[] args) throws Exception {
        pickGuy();
        System.out.println("today is day " + day + "\nthe daily quota is $ " + quota);
        menu();
    }
    
    public static void menu(){
        System.out.println("what you want to do\n1 = gamble\n2 = get stats\n3 = go to store\n4 = actions\n5 = inventory\n6 = go to next day");
        int choice = input.nextInt();
        if (choice == 1){
            player.gamble();
            menu();
        } else if (choice == 2){
            System.out.println(player.getStats());
            menu();
        } else if (choice == 3){
            new Store(player).storeMenu();
            menu();
        }else if (choice == 4){
            new Actions(player).actions();
            menu();
        } else if (choice == 5){
            System.out.println(player.getInventory());
            menu();
        } else if(choice == 6){
            player.setMoney(player.getMoney() - quota);
            if (player.checkGameOver()){
                System.out.println("game over");
                System.exit(0);
            }
            day += 1;
            quota = (int) (day * 1.2 * 100 + (int)(Math.random()*(100-1+1)+1));
            days();
            menu();
        } else {
            System.out.println("choose a valid number");
            menu();
        }
    }

    public static void pickGuy(){
        System.out.println("pick your class\n1 = normal\n2 = rich (easy)\n3 = poor (hard)");
        int guyChoice = input.nextInt();

        if (guyChoice == 1){
            player = new Guy(80, 100, Guy.guyName(), 50, 40);
        } else if (guyChoice == 2){
            player = new Guy(Guy.guyName());
        } else if (guyChoice == 3){
            player = new Guy(Guy.guyName(), true);
        }
    }

    public static void days(){
        System.out.println("today is day " + day + "\nthe daily quota is $ " + quota);
        int fun = (int)(Math.random()*(100-1+1)+1);

        if (player.getDepression()){
            System.out.println("you have depression\n-30 happiness");
            player.setHappy(player.getHappy() - 30);
            if (player.checkGameOver()){
                System.out.println("game over");
                System.exit(0);
            }
        }

        player.setHealth(player.getHealth() - 10);
        player.setHunger(player.getHunger() + 20);
        if (player.checkGameOver()){
            System.out.println("game over");
            System.exit(0);
        }

        if (fun > 60 && fun <= 100){
            
        } else if (fun <= 60 && fun > 40){
            if (player.getGymMembership()){
                System.out.println("you broke your foot\n-25 health");
                player.setHealth(player.getHealth() - 25);
                if (player.checkGameOver()){
                    System.out.println("game over");
                    System.exit(0);
                }
            } else {
                System.out.println("you broke your foot\n-40 health\n-$50");
                player.setHealth(player.getHealth() - 40);
                player.setMoney(player.getMoney() - 50);
                if (player.checkGameOver()){
                    System.out.println("game over");
                    System.exit(0);
                }
            }
        } else if (fun <= 40 && fun > 20){
            if (!player.getDepression()){
                System.out.println("you got depression\n-30 happiness");
                player.setDepression();
                player.setHappy(player.getHappy() - 30);
                if (player.checkGameOver()){
                    System.out.println("game over");
                    System.exit(0);
                }
            }
        } else {
            System.out.println("you went to bed hungry\n+40 hunger");
            player.setHunger(player.getHunger() + 40);
            if (player.checkGameOver()){
                System.out.println("game over");
                System.exit(0);
            }
        }
    }
}