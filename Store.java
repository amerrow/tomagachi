import java.util.Scanner;

public class Store {
    private static Scanner input = new Scanner(System.in);
    private Guy player;
    public Store(Guy player){
        this.player = player;
    }

    public boolean buy(int price){
        if (player.getMoney() >= price){
            player.setMoney(player.getMoney() - price);
            return true;
        }
        System.out.println("too broke");
        return false;
    }

    public void storeMenu(){
        System.out.println("what do you want to buy\n1 = food\n2 = upgrades\n3 = lottery ticket ($20)\n4 = go back to menu");
        int storeChoice = input.nextInt();

        if (storeChoice == 1){
            System.out.println("what you want to buy\n1 = pizza ($20)\n2 = tacos ($15)");
            int foodChoice = input.nextInt();
            
            if (foodChoice == 1){
                if (buy(20)){
                    System.out.println("you bought a pizza\n-$20");
                }
            } else if (foodChoice == 2){
                if (buy(15)){
                    System.out.println("you bought tacos\n-$15");
                }
            }
        } else if (storeChoice == 2){
            System.out.println("what you want to buy\n1 = lucky charm ($30)\n2 = gym membership ($25)\n3 = lottery boost ($20)");
            int upgradeChoice = input.nextInt();

            if (upgradeChoice == 1){
                if (buy(30)){
                    System.out.println("you bought a lucky charm\nyou have greater odds in gambling\n-$30");
                }
            } else if (upgradeChoice == 2){
                if (buy(25)){
                    System.out.println("you bought a gym membership\nyou are less likely to get hurt\n-$25");
                }
            } else if (upgradeChoice == 3){
                if (buy(20)){
                    System.out.println("you bought a lottery boost\nyou have a greater chance of winning the lottery\n-$20");
                }
            } else {
                System.out.println("choose a valid number");
                storeMenu();
            }
        } else if (storeChoice == 3){
            if (buy(30)){
                System.out.println("you bought a lottery ticket\n-$20");
            }
        } else if (storeChoice == 4){
            APP.menu();
        }
    }
}
