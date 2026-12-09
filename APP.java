import java.util.Scanner;
public class APP {
    private static Guy player;
    
    public static void main(String[] args) throws Exception {
        player = new Guy(100, 100, Guy.guyName(), 50, 0);
        menu();
    }
    
    public static void menu(){
        System.out.println("choose what you want to do\n1 = gamble\n2 = get stats");
        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();
        if (choice == 1){
            player.gamble();
        } else if (choice == 2){
            player.getStats();
        }
    }
}