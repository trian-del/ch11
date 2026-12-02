public class VirtualPet {
    private String name;
    private boolean dead;
    private int hunger, happiness;
    public VirtualPet(String thisName) {
        hunger = 5;
        happiness = 5;
        name = thisName;
    }

    public VirtualPet(String thisName, int thisHunger, int thisHappiness) {
        hunger = thisHunger;
        happiness = thisHappiness;
        name = thisName;
    }

    public String getName() {
        return name;
    }

    public int getHunger() {
        return hunger;
    }

    public int getHappiness() {
        return happiness;
    }

    public void feed() {
        if (!dead) {
            hunger -= 3;
            happiness-=4;
        }
        if (hunger < 0) {
            hunger = 0;
            dead = true;
        }
        if (happiness < 0) {
            happiness = 0;
            dead = true;
        }
    }

    public void play() {
        if (!dead) {
            happiness += 2;
            hunger += 1;
        }
        if (happiness > 10)
            happiness = 10;
        if (hunger > 10) {
            hunger = 10;
            dead = true;
        }
    }

    public boolean isHappy() {
        if (happiness >= 7 && hunger <= 4)
            return true;
        else
            return false;
    }

    public String isDead() {
        if (hunger == 10)
            return " is dead by hunger";
        else if (happiness == 0)
            return " is dead by unhappiness";
        else if (hunger == 0) 
            return " is dead by overfeeding";
        else if(hunger == 10 && happiness == 0 || hunger == 0 && happiness == 0)
            return " is dead by everything";
        else
            return " is alive";
    }

    public String toString() {
        return name + " (hunger " + hunger + ", happiness " + happiness + "), " + name + isDead();
    }
}
