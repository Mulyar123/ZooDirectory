class NoPoolEnclosure extends BaseEnclosure {
    
    NoPoolEnclosure(int number, double volume) {
        super(number, volume);
    }
    
    @Override
    public boolean hasPool() {
        return false;   // basseyn net
    }
    
    @Override
    public void print() {
        super.print();
    }
}