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
        storeMenu();
        return false;
    }

    public void storeMenu(){
        System.out.println("what do you want to buy\n1 = food\n2 = upgrades\n3 = lottery ticket ($20)\n4 = leave");
        int storeChoice = input.nextInt();

        if (storeChoice == 1){
            System.out.println("what you want to buy\n1 = pizza ($20)\n2 = tacos ($15)\n3 = leave");
            int foodChoice = input.nextInt();
            
            if (foodChoice == 1){
                if (buy(20)){
                    System.out.println("you bought a pizza\n-$20");
                    player.setAmtPizza(player.getAmtPizza() + 1);
                    storeMenu();
                } 
            } else if (foodChoice == 2){
                if (buy(15)){
                    System.out.println("you bought tacos\n-$15");
                    player.setAmtTaco(player.getAmtTaco() + 1);
                    storeMenu();
                }
            } else if (foodChoice == 3){
                storeMenu();
            } else {
                System.out.println("choose a valid number");
                storeMenu();
            }
        } else if (storeChoice == 2){
            System.out.println("what you want to buy\n1 = lucky charm ($30)\n2 = health insurance ($45)\n3 = lottery boost ($20)\n4 = therapy ($60)\n5 = leave");
            int upgradeChoice = input.nextInt();

            if (upgradeChoice == 1){
                if (buy(30) && !player.getLuckyCharm()){
                    System.out.println("you bought a lucky charm\nyou have greater odds in gambling\n-$30");
                    player.setLuckyCharm();
                    storeMenu();
                } else {
                    System.out.println("you already have this upgrade");
                    storeMenu();
                }
            } else if (upgradeChoice == 2){
                if (buy(45) && !player.getGymMembership()){
                    System.out.println("you bought health insurance\nyou pay less if you get hurt\n-$45");
                    player.setGymMembership();
                    storeMenu();
                } else {
                    System.out.println("you already have this upgrade");
                    storeMenu();
                }
            } else if (upgradeChoice == 3){
                if (buy(20) && !player.getLotteryBoost()){
                    System.out.println("you bought a lottery boost\nyou get more money from winning the lottery\n-$20");
                    player.setLotteryBoost();
                    storeMenu();
                } else {
                    System.out.println("you already have this upgrade");
                    storeMenu();
                }
            } else if (upgradeChoice == 4){
                if (player.getDepression()){
                    if (buy(60)){
                        System.out.println("you went to therapy\nyou no longer have depression\n-$60");
                        player.setDepression();
                        storeMenu();
                    }
                } else {
                    System.out.println("you dont have depression");
                    storeMenu();
                }
            } else if (upgradeChoice == 5){
                storeMenu();
            }else {
                System.out.println("choose a valid number");
                storeMenu();
            }
        } else if (storeChoice == 3){
            if (buy(30)){
                System.out.println("you bought a lottery ticket\n-$20");
                player.setAmtTicket(player.getAmtTicket() + 1);
                storeMenu();
            }
        } else if (storeChoice == 4){
            APP.menu();
        }
    }

    
}
