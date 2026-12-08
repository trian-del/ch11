
public class ClickCounter {
    private int count, f;
    public ClickCounter(int count) {
        this.f = count;
    }
    
    public void click() {
        count++;
        if(count > f) count = f;
    }
    
    public void reset() {
        count = 0;
    }
    
    public int getCount() {
        return count;
    }
    
    public boolean isFull() {
        return count == f;
    }
    
    public String toString() {
        return "Count: " + count + "/" + f;
    }
    
}
