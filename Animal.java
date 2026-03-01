import java.util.HashMap;
import java.util.Map;

public abstract class Animal {
    protected String name;
    protected int hunger;
    protected int thirst;
    protected int energy;
    protected int drowsiness;
    protected int mood;
    protected Map<String, Integer> foods = new HashMap<>();
    protected Map<String, Integer> activites = new HashMap<>();

    public int getMood() {
        return mood;
    }
    public int getHunger() {
        return hunger;
    }
    public int getThirst() {
        return thirst;
    }
    public int getEnergy() {
        return energy;
    }
    public int getDrowsiness() {
        return drowsiness;
    }
    public abstract void eat(String foodName);
    public abstract void play(String actName);

    public Animal(String name){
        this.name = name;
        this.drowsiness=50;
        this.energy=50;
        this.hunger=50;
        this.thirst=50;
        this.mood = 5;
        foods.put("cucumber", 10);
        foods.put("lettuce", 5);
        foods.put("cheese", 5);
        activites.put("patting",10);
        activites.put("go around",15);
    }
    public void showFoods() {
        System.out.println("Available foods:");
        for (String key : foods.keySet()) {
            System.out.println("- " + key);
        }
    }
    public void showactivites() {
        System.out.println("Available activities:");
        for (String key : activites.keySet()) {
            System.out.println("- " + key);
        }
    }
    public Map<String, Integer> getFoods() {
        return foods;
    }

    public Map<String, Integer> getActivities() {
        return activites;
    }
    public void showStatus(){
        System.out.println(name+ " status");
        System.out.println("his hunger level is "+hunger);
        System.out.println("his drowsiness level is "+drowsiness);
        System.out.println("his thirst level is "+thirst);
        System.out.println("his energy level is "+energy);
        System.out.println("his mood level is "+mood);
    }
    public void updatePerTurn(){
        hunger += 10;
        thirst += 10;
        drowsiness += 10;
        energy -= 5;
    }
    public void effect(char choice,String list){

        if (choice == 's') {
            drowsiness -= 50;
            mood += 5;
            energy+=30;
        }
        else if (choice == 'd') {
            thirst -= 35;
            mood += 5;
        }
        else if(choice=='e'){
            showFoods();
            eat( list);
        }
        else if(choice=='p'){
            showactivites();
            play(list);
        }
        else
            System.out.println("Invalid choice please enter correct");
    }

    public void logic(){
        if(hunger>100)hunger = 100;
        if(hunger<0)hunger = 0;

        if(drowsiness>100)drowsiness=100;
        if(drowsiness<0)drowsiness =0;

        if(thirst>100)thirst = 100;
        if(thirst<0)thirst =0;

        if(energy>100)energy = 100;
        if(energy<0)energy =0;

        if(mood>100)mood =100;
        if(mood<0)mood = 0;

        if(drowsiness==100)mood /=2;
        if(hunger>=90)mood-=10;
        if(thirst>=90)mood-=10;
        if(energy<=5)mood-=10;

        if(mood<0)mood = 0;
    };
}
