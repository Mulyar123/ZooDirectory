import java.util.*;

public abstract class BaseEnclosure {
    private int number;
    private double volume;
    private ArrayList<Monkey> monkeys;
    
    public BaseEnclosure(int number, double volume) {
        this.number = number;
        this.volume = volume;
        this.monkeys = new ArrayList<Monkey>();
    }
    
   
    public int getNumber() { return number; }
    public double getVolume() { return volume; }
    public ArrayList<Monkey> getMonkeys() { return monkeys; }
    
  
    public void setNumber(int number) { this.number = number; }
    public void setVolume(double volume) { this.volume = volume; }
    
   public void addMonkey(Monkey m) {
    monkeys.add(m);
    m.setEnclosureNumber(this.number);  
}
    
    public void removeMonkey(Monkey m) { // delet Monkey
        monkeys.remove(m);
    }
    
    public int getMonkeyCount() { //Skok Monkey
        return monkeys.size();
    }
    
    public int getAggressiveCount() {  //Skok Monkey agry in voler
        int count = 0;
        for (int i = 0; i < monkeys.size(); i++) {
            if (monkeys.get(i).isAggressive()) {
                count++;
            }
        }
        return count;
    }
    
    public abstract boolean hasPool(); // proverka detey na basseyn
    
    public void print() { //est li basseyn
        String poolText;
        if (hasPool()) {
            poolText = "yes";
        } else {
            poolText = "no";
        }
        
        System.out.println("Enclosure #" + number + " | Volume:" + volume +
                         " | Pool:" + poolText +
                         " | Monkeys:" + getMonkeyCount() +
                         " | Aggressive:" + getAggressiveCount());
    }
}