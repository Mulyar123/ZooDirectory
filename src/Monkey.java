public abstract class Monkey {
    private String name;
    private double height;
    private double weight;
    private String genus;
    private boolean hasTail;
    private boolean isAggressive;
    private int enclosureNumber;
    
    public Monkey(String name, double height, double weight, String genus,
                  boolean hasTail, boolean isAggressive, int enclosureNumber) {
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.genus = genus;
        this.hasTail = hasTail;
        this.isAggressive = isAggressive;
        this.enclosureNumber = enclosureNumber;
    }
    
    
    public String getName() { return name; }
    public double getHeight() { return height; }
    public double getWeight() { return weight; }
    public String getGenus() { return genus; }
    public boolean hasTail() { return hasTail; }
    public boolean isAggressive() { return isAggressive; }
    public int getEnclosureNumber() { return enclosureNumber; }
    
   
    public void setEnclosureNumber(int enclosureNumber) { 
        this.enclosureNumber = enclosureNumber; 
    }
    
    public abstract String getFamily(); // nasledovanie semeystva
    public abstract String getSpecialFeature(); // Osobennost vida
    
    public void print() { // vivod info
        String tailText;
        if (hasTail) {
            tailText = "yes";
        } else {
            tailText = "no";
        }
        
        String aggressiveText;
        if (isAggressive) {
            aggressiveText = "yes";
        } else {
            aggressiveText = "no";
        }
        
        System.out.println(name + " | Height:" + height + " | Weight:" + weight +
                         " | Family:" + getFamily() + " | Genus:" + genus +
                         " | Tail:" + tailText + " | Aggressive:" + aggressiveText +
                         " | Enclosure:" + enclosureNumber + " | " + getSpecialFeature());
    }
}