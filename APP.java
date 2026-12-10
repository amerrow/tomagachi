import java.util.Scanner;
public class APP {
    private static Guy player;
    public static Scanner input = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        player = new Guy(100, 100, Guy.guyName(), 50, 0);
        menu();
    }
    
    public static void menu(){
        System.out.println("what you want to do\n1 = gamble\n2 = get stats\n3 = go to store");
        int choice = input.nextInt();
        if (choice == 1){
            player.gamble();
            menu();
        } else if (choice == 2){
            System.out.println(player.getStats());
            menu();
        } else if (choice == 3){
            System.out.println("what do you want to eat?\n1 = pizza\n2 = taco");
            int food = input.nextInt();
            player.eat(food);
            menu();
        }else {
            System.out.println("choose a valid number");
            menu();
        }
    }
}