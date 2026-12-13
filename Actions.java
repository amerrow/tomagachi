import java.util.Scanner;

public class Actions {
    private Guy player;
    private static Scanner input = new Scanner(System.in);

    public Actions(Guy player){
        this.player = player;
    }
    
    public void actionEat(){
        System.out.println("what do you want to eat?\n1 = tacos\n2 = pizza\n3 = leave");
        int food = input.nextInt();
        
        if (food == 1){
            if (canDoTaco()){
                player.eat(food);
                actions();
            }
        } else if (food == 2){
            if (canDoPizza()){
                player.eat(food);
                actions();
            }
        } else if (food == 3){
            actions();
        } else {
            System.out.println("choose a valid number");
            actions();
        }
        
    }

    public void actions(){
        System.out.println("what do you want to do\n1 = eat food\n2 = open lottery ticket\n3 = leave");
        int actionChoice = input.nextInt();

        if (actionChoice == 1){
            actionEat();
            actions();
        } else if (actionChoice == 2){
            if (canDoTicket()){
                player.openTicket();
                actions();
            }
        } else if (actionChoice == 3){
            APP.menu();
        } else {
            System.out.println("choose a valid number");
            actions();
        }
    }

    public boolean canDoTaco(){
        if (player.getAmtTaco() > 0){
            player.setAmtTaco(player.getAmtTaco() - 1);
            return true;
        }
        System.out.println("you ran out of tacos");
        actions();
        return false;
    }

    public boolean canDoPizza(){
        if (player.getAmtPizza() > 0){
            player.setAmtPizza(player.getAmtPizza() - 1);
            return true;
        }
        System.out.println("you ran out of pizza");
        actions();
        return false;
    }

    public boolean canDoTicket(){
        if (player.getAmtTicket() > 0){
            player.setAmtTicket(player.getAmtTicket() - 1);
            return true;
        }
        System.out.println("you ran out of tickets");
        actions();
        return false;
    }
}
