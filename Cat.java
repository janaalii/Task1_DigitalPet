
public class Cat extends Animal{
    public Cat(String name){
        super(name);
        foods.put("fish", 25);
        foods.put("chicken", 30);
        foods.put("sugar",-25);
        foods.put("coffee",-20);
        activites.put("chase mouse", 35);
        activites.put("scratch post", 15);
        activites.put("jumping from building",-35);
    }
    @Override
    public void eat(String foodName) {
        if (!foods.containsKey(foodName)) { //contain key
            System.out.println("This food is not available!");
            return;
        }
        int effectValue = foods.get(foodName);//sec bta33 el map

        hunger -= effectValue;
        mood += effectValue / 2;

        System.out.println(name + " eats " + foodName);
        System.out.println("Hunger -" + effectValue);
        System.out.println("Mood +" + (effectValue / 2));

        if(effectValue > 0){
            System.out.println("(๑ᵔ⤙ᵔ๑) " + name + " eats " + foodName + " and loves it! Yaaay!");
        } else {
            System.out.println("(｡•́︿•̀｡) " + name + " eats " + foodName + " and feels sick! Ouch!");
        }

        logic();
    }

    @Override
    public void play(String actName) {
        if (!activites.containsKey(actName)) {
            System.out.println("This activity is not available!");
            return;
        }

        int effectValue = activites.get(actName);

        mood += effectValue / 2 +2;
        drowsiness+=effectValue / 3;

        System.out.println(name + " does " + actName);
        System.out.println("Mood +" + effectValue);
        System.out.println("Energy -" + (effectValue / 2 +2));
        System.out.println("Drowsiness +" + (effectValue / 3));

        if(effectValue > 0){
            System.out.println("(✿◕‿◕✿) " + name + " does " + actName + "! Yaaay! So fun!");
        } else {
            System.out.println("(╬ Ò﹏Ó) " + name + " does " + actName + " and gets hurt! Ouch!");
        }

        logic();
    }
}

