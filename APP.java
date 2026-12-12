import java.util.Scanner;
public class APP {
    private static Guy player;
    public static Scanner input = new Scanner(System.in);
    private int day = 1;
    private int quota = (int) (day * 1.2 * 100);

    public static void main(String[] args) throws Exception {
        pickGuy();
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
        } else if (choice == 5){
            System.out.println(player.getInventory());
        } else {
            System.out.println("choose a valid number");
            menu();
        }
    }

    public static void pickGuy(){
        System.out.println("pick your class\n1 = normal\n2 = rich (easy)\n3 = poor (hard)");
        int guyChoice = input.nextInt();

        if (guyChoice == 1){
            player = new Guy(100, 100, Guy.guyName(), 50, 40);
        } else if (guyChoice == 2){
            player = new Guy(Guy.guyName());
        } else if (guyChoice == 3){
            player = new Guy(Guy.guyName(), true);
        }
    }

    public void days(){
        System.out.println("today is day " + day + "\nthe daily quota is $ " + quota);
        int fun = (int)(Math.random()*(100-1+1)+1);

        if (player.getDepression()){
            System.out.println("you have depression\n-30 happiness");
        }

        if (fun > 60 && fun <= 100){
            
        } else if (fun <= 60 && fun > 40){
            if (player.getGymMembership()){
                System.out.println("you broke your foot\n-25 health");
                player.setHealth(player.getHealth() - 25);
            } else {
                System.out.println("your broke your foot\n-40 health\n-$50");
                player.setHealth(player.getHealth() - 40);
                player.setMoney(player.getMoney() - 50);

            }
        } else if (fun <= 40 && fun > 20){
            if (!player.getDepression()){
                System.out.println("you got depression\n-30 happiness");
            }
        } else {
            System.out.println("you went to bed hungry\n+40 hunger");
        }
    }
}