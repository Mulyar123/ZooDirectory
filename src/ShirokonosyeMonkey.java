class ShirokonosyeMonkey extends Monkey {
    private boolean hasGraspingTail;
    
    public ShirokonosyeMonkey(String name, double height, double weight, String genus,
                              boolean hasTail, boolean isAggressive, int enclosureNumber,
                              boolean hasGraspingTail) {
        super(name, height, weight, genus, hasTail, isAggressive, enclosureNumber);
        this.hasGraspingTail = hasGraspingTail;
    }
    
    public boolean hasGraspingTail() { return hasGraspingTail; }
    public void setHasGraspingTail(boolean hasGraspingTail) { this.hasGraspingTail = hasGraspingTail; }

    @Override
    public String getFamily() {
        return "shirokonosye";
    }
    
    @Override
    public String getSpecialFeature() {
        if (hasGraspingTail) {
            return "Has tail";
        } else {
            return "No tail";
        }
    }
}