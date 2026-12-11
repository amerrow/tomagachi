import java.util.Scanner;

public class Actions {
    private Guy player;
    private static Scanner input = new Scanner(System.in);

    public Actions(Guy player){
        this.player = player;
    }
    
    public void actionEat(){
        System.out.println("what do you want to eat?\n1 = pizza\n2 = taco");
        int food = input.nextInt();
        player.eat(food);
    }
   
}
