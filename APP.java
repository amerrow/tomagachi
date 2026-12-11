import java.util.Scanner;
public class APP {
    private static Guy player;
    public static Scanner input = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        pickGuy();
        menu();
    }
    
    public static void menu(){
        System.out.println("what you want to do\n1 = gamble\n2 = get stats\n3 = go to store\n4 = actions");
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
        }else {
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
}