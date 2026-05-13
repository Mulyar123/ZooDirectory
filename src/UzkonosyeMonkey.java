class UzkonosyeMonkey extends Monkey {
    private boolean likesToSwim;
    
    public UzkonosyeMonkey(String name, double height, double weight, String genus,
                           boolean hasTail, boolean isAggressive, int enclosureNumber,
                           boolean likesToSwim) {
        super(name, height, weight, genus, hasTail, isAggressive, enclosureNumber);
        this.likesToSwim = likesToSwim;
    }
    
    public boolean likesToSwim() { return likesToSwim; }
    public void setLikesToSwim(boolean likesToSwim) { this.likesToSwim = likesToSwim; }
    
    @Override
    public String getFamily() {
        return "uzkonosye";
    }
    
    @Override
    public String getSpecialFeature() {
        if (likesToSwim) {
            return "Likes to swim";
        } else {
            return "Does not like to swim";
        }
    }
}