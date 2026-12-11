import java.util.Scanner;
public class APP {
    private static Guy player;
    public static Scanner input = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        player = new Guy(100, 100, Guy.guyName(), 50, 0);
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
            
            menu();
        }else {
            System.out.println("choose a valid number");
            menu();
        }
    }
}