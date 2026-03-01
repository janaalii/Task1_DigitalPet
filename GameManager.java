public class GameManager {
    private int turns;
    private Animal currentAnimal;

    public GameManager (Animal animal){
        this.currentAnimal = animal;
        this.turns = 0;
    }
    public void startGame(char choice,String list){
        currentAnimal.effect( choice,list);
        currentAnimal.updatePerTurn();
        currentAnimal.logic();
        turns++;
        currentAnimal.showStatus();
    }

    public boolean isWin() {
        if (currentAnimal.getMood() == 100)
        return true;
        return false;
    }
    public boolean isLose(){
        if (currentAnimal.getHunger()>=100
                ||currentAnimal.getThirst()>=100
                ||currentAnimal.getMood()<=0)
        return true;
        return false;
    }
}
