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
    private boolean hasDepression;
    private int amtTaco;
    private int amtTicket;
    private int amtPizza;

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
        money = 20;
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

    public String getInventory(){
        return"  items\ntacos: " + amtTaco + "\npizza: " + amtPizza + "\ntickets: " + amtTicket + 
        "\n\n  upgrades\nlucky charm: " + hasLuckyCharm + "\nhealth insurance: " + hasGymMembership + "\nlottery boost: " + hasLotteryBoost;
    }

    public int getMoney(){
        return money;
    }

    public void setMoney(int money){
        this.money = money;
    }

    public void eat(int typeFood){
        if (typeFood == 1){
            System.out.println("you ate pizza\n-30 hunger\n+20 health");
            hunger -= 30;
            health += 20;
        } else if (typeFood == 2){
            System.out.println("you ate tacos\n-20 hunger\n+20 health");
            hunger -= 20;
            health += 20;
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
        if (ticket > 40){
            System.out.println("you won nothing");
        } else if (ticket > 5){
            if (getLotteryBoost()){
                System.out.println("you won the small prize\n+$60");
                money += 60;
            }
            System.out.println("you won the small prize\n+$40");
            money += 40;
        } else if (ticket > 1){
            if (getLotteryBoost()){
                System.out.println("you won the big prize\n+$200");
                money += 200;
            }
            System.out.println("you won the big prize\n+$100");
            money += 100;
        } else {
            if (getLotteryBoost()){
                System.out.println("you won the JACKPOT\n+$10000");
                money += 10000;
            }
            System.out.println("you won the JACKPOT\n+$5000");
            money += 5000;
        }
    }

    public boolean checkGameOver(){
        if (money <= 0){
            System.out.println("money went to 0");
            return true;
        }
        if (hunger >= 100){
            System.out.println("hunger went to 100");
            return true;
        }
        if (happy <= 0){
            System.out.println("happy went to 0");
            return true;
        }
        if (health <= 0){
            System.out.println("health went to 0");
            return true;
        }
        return false;
    }

    public int getAmtTaco(){
        return amtTaco;
    }

    public void setAmtTaco(int amtTaco){
        this.amtTaco = amtTaco;
    }

    public int getAmtTicket(){
        return amtTicket;
    }

    public void setAmtTicket(int amtTicket){
        this.amtTicket = amtTicket;
    }

    public int getAmtPizza(){
        return amtPizza;
    }

    public void setAmtPizza(int amtPizza){
        this.amtPizza = amtPizza;
    }

    public boolean getGymMembership(){
        return hasGymMembership;
    }

    public void setGymMembership(){
        this.hasGymMembership = !this.hasGymMembership;
    }

    public boolean getLuckyCharm(){
        return hasLuckyCharm;
    }

    public void setLuckyCharm(){
        this.hasLuckyCharm = !this.hasLuckyCharm;
    }

    public boolean getLotteryBoost(){
        return hasLotteryBoost;
    }

    public void setLotteryBoost(){
        this.hasLotteryBoost = !this.hasLotteryBoost;
    }

    public int getHealth(){
        return health;
    }

    public void setHealth(int health){
        this.health = health;
    }

    public boolean getDepression(){
        return hasDepression;
    }

    public void setDepression(){
        this.hasDepression = !this.hasDepression;
    }

    public int getHappy(){
        return happy;
    }

    public void setHappy(int happy){
        this.happy = happy;
    }

    public int getHunger(){
        return hunger;
    }

    public void setHunger(int hunger){
        this.hunger = hunger;
    }
}