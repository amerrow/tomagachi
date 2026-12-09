import java.util.Scanner;

public class Guy{
    private int health;
    private int money;
    private String name;
    private int happy;
    private int hunger;

    public Guy(int h, int m, String n, int hap, int hun){
        health = h;
        money = m;
        name = n;
        happy = hap;
        hunger = hun;
    }

    public static String guyName(){
        System.out.println("whats the name of your guy?");
        Scanner input = new Scanner(System.in);
        String guyName = input.nextLine();
        
        return guyName;
    }

    public void getStats(){
        System.out.println("name: " + name);
        System.out.println("health: " + health);
        System.out.println("money: " + money);
        System.out.println("happiness: " + happy);
        System.out.println("hunger: " + hunger);
    }

    public int getMoney(){
        return money;
    }

    public void setMoney(int money){
        this.money = money;
    }

    public void eat(String typeFood){
        if (typeFood.equals("pizza")){
            happy += 20;
            hunger -= 40;
            money -= 15;
        }
        if (typeFood.equals("taco")){
            happy += 15;
            hunger -= 30;
            money -= 10;
        }
    }

    public int gamble(){
        Blackjack blackjack = new Blackjack(this);
        blackjack.gamin();

        return money;
    }
}