import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        System.out.println("Welcom to Didital Pet Game!");
        //System.out.println("Would you like to start the game!");
        Scanner sc = new Scanner(System.in);

//        Boolean ans = sc.nextBoolean();
//        if(ans) System.out.println("Then lets start");
//        else return;

        System.out.println("Choose The PET You Want:");
        System.out.println("1 - Cat");
        System.out.println("2 - Dog");
        System.out.println("3 - Parrot");
        int aniType = sc.nextInt();

        while(aniType != 1 && aniType != 2 && aniType != 3){
            System.out.println("Invalid choice! Please enter 1, 2, or 3.");
            System.out.println("1 - Cat");
            System.out.println("2 - Dog");
            System.out.println("3 - Parrot");
            aniType = sc.nextInt();
        }
        sc.nextLine(); //buffer

        Animal animal = null;
        System.out.println("Choose your pet's name");
        String name = sc.nextLine();


        if(aniType==1) animal = new Cat(name);
        else if (aniType == 2) animal = new Dog(name);
        else if(aniType==3) animal = new Parrot(name);

        GameManager game = new GameManager(animal);
        System.out.println("Game Started with " + name + "!");
        System.out.println("here is your pet's status try your best to keep it happy");
        animal.showStatus();

        while(!game.isLose()&&!game.isWin()){

            if(animal.getHunger() >= 70) System.out.println("BEWARE! " + animal.name + " is hungry! Feed them soon!");
            if(animal.getThirst() >= 70) System.out.println("BEWARE! " + animal.name + " is thirsty! Give them water!");

            if(animal.getEnergy() == 0){
                System.out.println("(︶｡︶✽) zZ " + animal.name + " is too tired! You must put them to sleep!");
                System.out.println("s - Sleep");
                char sleepy = sc.next().charAt(0);
                sc.nextLine();
                if(sleepy == 's'){
                    game.startGame('s', "");
                } else {
                    System.out.println(animal.name +" can not do anything except sleep");
                }
                animal.logic();
                continue;
            }

            System.out.println("\nChoose action:");
            System.out.println("e - Eat");
            System.out.println("p - Play");
            System.out.println("d - Drink");
            System.out.println("s - Sleep");

            char action = sc.next().charAt(0);
            sc.nextLine();

            if(action != 'e' && action != 'p' && action != 'd' && action != 's'){
                System.out.println("Invalid choice! Please enter e, p, d, or s.");
                continue;
            }

            String list = "";
            if(action == 'e'){
                animal.showFoods();
                System.out.println("enter the food from the list:");
                list = sc.nextLine();

                while(!animal.getFoods().containsKey(list)){
                    System.out.println("Invalid food! Please choose from the list:");
                    animal.showFoods();
                    list = sc.nextLine();
                }
            }
            if(action == 'p'){
                animal.showactivites();
                System.out.println("enter an activity from the list:");
                list = sc.nextLine();

                while(!animal.getActivities().containsKey(list)){
                    System.out.println("Invalid activity! Please choose from the list:");
                    animal.showactivites();
                    list = sc.nextLine();
                }
            }
            game.startGame(action,list);
        }
        if(game.isWin())
            System.out.println("CONGRATULATION you won! your pet is happy");
        else if(game.isLose())
            System.out.println("Unfortunately you lost!! your pet is dead");
    }
}
