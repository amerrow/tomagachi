import java.util.Scanner;

public class Guy{
    private int health;
    private int money;
    private String name;
    private int happy;
    private int hunger;
    private boolean isPoor;
    private boolean hasLuckyCharm;
    private boolean hasGymMembership;
    private boolean hasLotteryBoost;

    public Guy(int h, int m, String n, int hap, int hun){
        health = h;
        money = m;
        name = n;
        happy = hap;
        hunger = hun;
    }

    public Guy(String n){
        health = 100;
        money = 10000;
        name = n;
        happy = 80;
        hunger = 20;
    }

    public Guy(String n, boolean poor){
        health = 70;
        money = 5;
        name = n;
        happy = 20;
        hunger = 60;
        isPoor = poor;
    }

    public static String guyName(){
        System.out.println("whats the name of your guy?");
        Scanner input = new Scanner(System.in);
        String guyName = input.nextLine();
        
        return guyName;
    }

    public String getStats(){
        return"name: " + name + "\nhealth: " + health + "\nmoney: " + money + "\nhappiness: " + happy + "\nhunger: " + hunger;
    }

    public int getMoney(){
        return money;
    }

    public void setMoney(int money){
        this.money = money;
    }

    public void eat(int typeFood){
        if (typeFood == 1){
            System.out.println("you ate pizza. you gained\n+20 happiness\n-30 hunger");
            happy += 20;
            hunger -= 30;
        } else if (typeFood == 2){
            System.out.println("you ate tacos. you gained\n+15 happiness\n-20 hunger");
            happy += 15;
            hunger -= 20;
        } else {
            System.out.println("choose a valid number");
            APP.menu();
        }
    }

    public int gamble(){
        Blackjack blackjack = new Blackjack(this);
        blackjack.gamin();

        return money;
    }

    public void openTicket(){
        int ticket = (int)(Math.random()*(100-1+1)+1);
    }
}