
public class Hero {

    private String name;
    private int maxHp, power, heroCount;

    public Hero(String name, int maxHp, int power) {
        this.name = name;
        this.maxHp = maxHp;
        this.power = power;
        heroCount++;
    }
    
    public String getName() {
        return name;
    }
    
    public int getHp() {
        return maxHp;
    }

}
