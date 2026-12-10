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
            System.out.println("you ate pizza. you gained\n+20 happiness\n-30 hunger\n-15 money");
            happy += 20;
            hunger -= 40;
            money -= 15;
        }
        if (typeFood == 2){
            System.out.println("you ate tacos. you gained\n+15 happiness\n-20 hunger\n-10 money");
            happy += 15;
            hunger -= 30;
            money -= 10;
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
}