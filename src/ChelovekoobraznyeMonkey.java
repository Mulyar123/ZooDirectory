public class ChelovekoobraznyeMonkey extends Monkey {
    private boolean needsLargeSpace;
    
    public ChelovekoobraznyeMonkey(String name, double height, double weight, String genus,
                                   boolean hasTail, boolean isAggressive, int enclosureNumber,
                                   boolean needsLargeSpace) {
        super(name, height, weight, genus, hasTail, isAggressive, enclosureNumber);
        this.needsLargeSpace = needsLargeSpace;
    }
    
    public boolean needsLargeSpace() { return needsLargeSpace; }     
    public void setNeedsLargeSpace(boolean needsLargeSpace) { this.needsLargeSpace = needsLargeSpace; }
    
    @Override
    public String getFamily() { return "chelovekoobraznye"; }
    
    @Override
    public String getSpecialFeature() {
        return needsLargeSpace ? "Needs large space" : "Does not need large space";
    }
}