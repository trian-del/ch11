
public class Hero {

    private String name;
    private int hp, maxHp, power;
    private static int heroCount;

    public Hero(String name, int maxHp, int power) {
        this.name = name;
        this.maxHp = maxHp;
        hp = maxHp;
        this.power = power;
        heroCount++;
    }
    
    public String getName() {
        return name;
    }
    
    public int getHp() {
        return hp;
    }
    
    public int getPower() {
        return power;
    }
    
    public static int getHeroCount() {
        return heroCount;
    } 
    
    public boolean isDefeated() {
        return hp==0;
    }
    
    public void takeDamage(int amount) {
        hp -= amount;
        if(hp<0) hp = 0;
    }
    
    public void heal(int amount) {
        if(!isDefeated()) {
            hp+=amount;
        }
        if(hp > maxHp) hp = maxHp;
    }
    
    public boolean attack(Hero target) {
        if(target.isDefeated() || target.getName().equals(name) || isDefeated()) {
            return false;
        } else {
            target.takeDamage(power);
            return true;
        }
    }
    
    public String toString() {
        if (isDefeated()) return name + " [DEFEATED]";
        return name + " [HP " + hp + "/" + maxHp + "]";
    }

}
